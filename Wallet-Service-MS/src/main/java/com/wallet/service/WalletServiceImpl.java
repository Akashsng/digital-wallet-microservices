package com.wallet.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.wallet.dtos.WalletRequestDTO;
import com.wallet.dtos.WalletResponseDTO;
import com.wallet.entities.Wallet;
import com.wallet.repositories.WalletRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
@Service
@Transactional
@AllArgsConstructor
public class WalletServiceImpl implements WalletService {
	private final WalletRepository walletRepository;
	private final ModelMapper modelMapper;
	

	@Override
	public WalletResponseDTO createWallet(WalletRequestDTO request) {
		walletRepository.findByUserId(request.getUserId())
        .ifPresent(w -> { throw new RuntimeException("Wallet already exists for this user"); });

			Wallet wallet = modelMapper.map(request, Wallet.class);
			wallet.setBalance(100.0);
			Wallet saved = walletRepository.save(wallet);

		return modelMapper.map(saved, WalletResponseDTO.class);
		
	}

}
