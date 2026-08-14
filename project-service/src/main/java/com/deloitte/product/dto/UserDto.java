package com.deloitte.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * Data Transfer Object (DTO) representing a user.
 */
public class UserDto {
	private int userId;
	private String role;
	private String name;
	private String email;
	private String password;
	private String profile;
}
