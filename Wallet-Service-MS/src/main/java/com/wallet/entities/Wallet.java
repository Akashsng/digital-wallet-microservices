package com.wallet.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@Table(name= "wallet")
@Entity
public class Wallet {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long walletId;

	    private Double balance;

	    @Column(nullable = false, unique = true)
	    private Long userId;

}
