package com.deloitte.issue.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/*
 * Feign client interface for interacting with the User Service
 */
@FeignClient(name = "user-service")
public interface UserFeign {
	@GetMapping("/users/{userId}")
	public ResponseEntity<?> getUserByUserId(@PathVariable int userId) ;
}
