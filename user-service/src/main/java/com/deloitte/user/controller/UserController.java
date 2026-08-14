package com.deloitte.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.user.dto.UserRequestDto;
import com.deloitte.user.dto.UserResponseDto;
import com.deloitte.user.entity.User;
import com.deloitte.user.exception.InCompleteUserDetailsException;
import com.deloitte.user.exception.UserAlreadyExistException;
import com.deloitte.user.exception.UserNotFoundException;
import com.deloitte.user.service.UserService;


/*
 * this is user controller class which is used to handle the user related requests and responses.
 */
@RestController
@RequestMapping("/users")
public class UserController {
	/*
	 * this is user service which is used for user related operations like add user, get user by id, get all users, login etc.
	 */
	UserService userService;
	UserController(UserService userService){
		this.userService = userService;
	}
	
	
	/*
	 * this method is used to get all users from the database.
	 */
	@GetMapping()
	public ResponseEntity<?> getAllUsers(){
		return ResponseEntity.ok().body((userService.getAllUsers()));
	}
	
	
	
	/*
	 * this method is used to add user to the database.
	 */
	
	@PostMapping()
	public ResponseEntity<?> addUser(@RequestBody User user) throws InCompleteUserDetailsException, UserAlreadyExistException{
		UserResponseDto response = new UserResponseDto();
		if(userService.addUser(user).isPresent()) {
			response.setUserId(user.getUserId());
			response.setRole(user.getRole());
			response.setName(user.getName());
			response.setEmail(user.getEmail());
			response.setProfile(user.getProfile());
			
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		
	}
	
	
	/*
	 * this method is used to login user to the application.
	 * it takes user object as input and returns response entity with status code and message.
	 * if login is successful then it returns status code 200 and message "User - {email} Logged in successfully"
	 * if login is unsuccessful then it returns status code 401 and message "Login failed \n Invalid email or password"
	 * 
	 * @param user
	 * @return ResponseEntity
	 * 
	 * @throws UserNotFoundException
	 */
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserRequestDto user){
		
		if(userService.login(user)) {
			
			return ResponseEntity.ok().body("User - "+user.getEmail()+" Logged in successfully");
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login failed \n Invalid email or password");
	}
	
	/*
	 * this method is used to get user by user id from the database.
	 * it takes user id as input and returns response entity with status code and user object.
	 * if user is found then it returns status code 200 and user object.
	 * if user is not found then it returns status code 404 and message "User with id {userId} not found"
	 * 
	 * @param userId
	 * @return ResponseEntity
	 * 
	 * @throws UserNotFoundException
	 */
	@GetMapping("/{userId}")
	public ResponseEntity<?> getUserByUserId(@PathVariable int userId) throws UserNotFoundException{
		return ResponseEntity.ok().body(userService.getUserByUserId(userId));
	}
	
	
	/*
	 * this method is used to get issues by user id from the database.
	 * it takes user id as input and returns response entity with status code and list of issues.
	 * if issues are found then it returns status code 200 and list of issues.
	 * if issues are not found then it returns status code 404 and message "No issues found for user with ID: {userId}"
	 * 
	 * @param userId
	 * @return ResponseEntity
	 * 
	 * @throws UserNotFoundException
	 */
	
	@GetMapping("/{userId}/issues")
	public ResponseEntity<?> getIssuesByUserId(
	        @PathVariable int userId)
	        throws UserNotFoundException {
if(userService.getIssuesByUserId(userId).isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No issues found for user with ID: " + userId);
}
	    return ResponseEntity.ok()
	            .body(userService.getIssuesByUserId(userId));
	}
	
	
	
	/*
	 * this method is used to get issues by username from the database.
	 * it takes username as input and returns response entity with status code and list of issues.
	 * if issues are found then it returns status code 200 and list of issues.
	 * if issues are not found then it returns status code 404 and message "No issues found for user with username: {username}"
	 * 
	 * @param username
	 * @return ResponseEntity
	 * 
	 * @throws UserNotFoundException
	 */
	
	@GetMapping("/username/{username}/issues")
	public ResponseEntity<?> getIssuesByUsername(@PathVariable String username) 
			throws UserNotFoundException {
		if(userService.getIssuesByUsername(username).isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No issues found for user with username: " + username);
		}
	    return ResponseEntity.ok().body(userService.getIssuesByUsername(username));
	}
	
	
	/*
	 * this method is used to get projects by user id from the database.
	 * it takes user id as input and returns response entity with status code and list of projects.
	 * if projects are found then it returns status code 200 and list of projects.
	 * if projects are not found then it returns status code 404 and message "No projects found for user with ID: {userId}"
	 * 
	 * @param userId
	 * @return ResponseEntity
	 * 
	 * @throws UserNotFoundException
	 */
	@GetMapping("/{userId}/projects")
	public ResponseEntity<?> getProjectsByUserId(
	        @PathVariable int userId)
	        throws UserNotFoundException {

	    return ResponseEntity.ok()
	            .body(userService.getProjectsByUserId(userId));
	}
	
}
