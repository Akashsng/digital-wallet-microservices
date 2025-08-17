package com.user.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserWalletResponseDTO {

	private Long userId;
    private String name;
    private String username;
    private String email;
    private String mobile;

    private Long walletId;
    private Double balance;
}
