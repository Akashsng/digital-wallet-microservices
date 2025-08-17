package com.wallet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dtos.WalletRequestDTO;
import com.wallet.service.WalletService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/wallet")
@AllArgsConstructor
public class WalletController {

	 private final WalletService walletService ;

	    @PostMapping("/create")
	    public ResponseEntity<?> createWallet(@RequestBody WalletRequestDTO request) {
	        return ResponseEntity.ok(walletService.createWallet(request));
	    }
}
