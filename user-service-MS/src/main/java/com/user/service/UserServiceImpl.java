package com.user.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.user.dtos.UserRequestDTO;
import com.user.dtos.UserWalletResponseDTO;
import com.user.dtos.WalletRequestDTO;
import com.user.dtos.WalletResponseDTO;
import com.user.entities.User;
import com.user.repositories.UserRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;
	private final RestTemplate restTemplate;
	
	
	@Override
	public UserWalletResponseDTO createUser(UserRequestDTO dto) {
		
		 if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
	            throw new RuntimeException("Username already exists");
	        }
		 
		 if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
	            throw new RuntimeException("Email already exists");
	        }
	        if (userRepository.findByMobile(dto.getMobile()).isPresent()) {
	            throw new RuntimeException("Mobile already exists");
	        }
		
	        // persist to  db
	        User user = modelMapper.map(dto, User.class);
	        User savedUser = userRepository.save(user);
	        
	        
	        try {
	            // Call Wallet Service
	            WalletRequestDTO walletReq = new WalletRequestDTO(savedUser.getId());
	            WalletResponseDTO walletResp = restTemplate.postForObject(
	                    "http://Wallet-Service-MS/wallet/create",
	                    walletReq,
	                    WalletResponseDTO.class
	            );

	            // Return merged response
	            return new UserWalletResponseDTO(
	                    savedUser.getId(),
	                    savedUser.getName(),
	                    savedUser.getUsername(),
	                    savedUser.getEmail(),
	                    savedUser.getMobile(),
	                    walletResp.getWalletId(),
	                    walletResp.getBalance()
	            );
	        } catch (Exception e) {
	            // Compensation rollback
	            userRepository.deleteById(savedUser.getId());
	            throw new RuntimeException("Signup failed: Wallet service unavailable, user not created.");
	        }
		
	}

}
