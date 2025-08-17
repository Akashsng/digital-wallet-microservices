package com.user.service;

import org.springframework.stereotype.Service;

import com.user.dtos.UserRequestDTO;
import com.user.dtos.UserResponseDTO;
import com.user.repositories.UserRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	
	
	@Override
	public UserResponseDTO createUser(UserRequestDTO dto) {
		
		return null;
	}

}
