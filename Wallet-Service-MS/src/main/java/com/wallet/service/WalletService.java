package com.wallet.service;

import com.wallet.dtos.WalletRequestDTO;
import com.wallet.dtos.WalletResponseDTO;

public interface WalletService {

	WalletResponseDTO createWallet(WalletRequestDTO request);

}
