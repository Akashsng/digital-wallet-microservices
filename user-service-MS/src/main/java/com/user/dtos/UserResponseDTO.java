package com.user.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class UserResponseDTO {
	private Long id;
    private String name;
    private String username;
    private String email;
    private String mobile;
}
