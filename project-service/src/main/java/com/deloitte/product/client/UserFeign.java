package com.deloitte.product.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.product.dto.UserDto;
import com.deloitte.product.exception.OwnerIdNotFoundException;

@FeignClient(name="user-service")
/**
 * Feign client interface for communicating with the User Service.
 * This interface defines methods for retrieving user information based on user ID.
 */
public interface UserFeign {
	@GetMapping("/users/{userId}")
	/**
	 * Retrieves user information for the specified user ID.
	 *
	 * @param userId The ID of the user to retrieve.
	 * @return ResponseEntity containing the UserDto for the specified user ID.
	 */
	public ResponseEntity<UserDto> getUserByUserId(@PathVariable int userId);
}
