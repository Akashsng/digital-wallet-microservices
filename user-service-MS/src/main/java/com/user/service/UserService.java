package com.user.service;

import com.user.dtos.UserRequestDTO;
import com.user.dtos.UserResponseDTO;
import com.user.dtos.UserWalletResponseDTO;

public interface UserService {

	UserWalletResponseDTO createUser(UserRequestDTO dto);

}
