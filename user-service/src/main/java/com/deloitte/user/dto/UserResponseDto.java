package com.deloitte.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
	private int userId;
	private String role;
	private String name;
	private String email;
	private String profile;
}
