package com.user.service;

import com.user.dtos.UserRequestDTO;
import com.user.dtos.UserResponseDTO;

public interface UserService {

	UserResponseDTO createUser(UserRequestDTO dto);

}
