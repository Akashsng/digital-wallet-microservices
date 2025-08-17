package com.wallet.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WalletResponseDTO {
	 private Long walletId;
	    private Long userId;
	    private Double balance;
}
