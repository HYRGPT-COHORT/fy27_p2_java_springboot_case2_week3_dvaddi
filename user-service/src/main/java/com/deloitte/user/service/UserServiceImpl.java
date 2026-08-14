package com.deloitte.user.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.deloitte.user.client.IssueFeign;
import com.deloitte.user.dto.IssueDto;
import com.deloitte.user.dto.ProjectDto;
import com.deloitte.user.dto.UserRequestDto;
import com.deloitte.user.dto.UserResponseDto;
import com.deloitte.user.entity.User;
import com.deloitte.user.exception.InCompleteUserDetailsException;
import com.deloitte.user.exception.UserAlreadyExistException;
import com.deloitte.user.exception.UserNotFoundException;
import com.deloitte.user.repository.UserRepository;

/*
 * UserServiceImpl class implements the UserService interface and provides the implementation for user-related operations.
 */
@Service
public class UserServiceImpl implements UserService {
	/*
	 * UserRepository is used to perform CRUD operations on the User entity.
	 * IssueFeign is used to communicate with the Issue service to fetch issues related to a user.
	 */
	private final UserRepository userRepository;
	private final IssueFeign issueFeign;
	private final RestTemplate restTemplate;
	UserServiceImpl(UserRepository userRepository, IssueFeign issueFeign, RestTemplate restTemplate) {
		this.userRepository = userRepository;
		this.issueFeign = issueFeign;
		this.restTemplate = restTemplate;
	}

	/*
	 * This method retrieves all users from the database.
	 * @return List of all users.
	 */
	@Override
	public List<UserResponseDto> getAllUsers() {
		
		List<User> users = userRepository.findAll();
		List<UserResponseDto> userResponseDtos = new ArrayList<>();
		for(User user : users) {
			UserResponseDto userResponseDto = new UserResponseDto();
			userResponseDto.setUserId(user.getUserId());
			userResponseDto.setName(user.getName());
			userResponseDto.setEmail(user.getEmail());
			userResponseDto.setProfile(user.getProfile());
			userResponseDto.setRole(user.getRole());
			userResponseDtos.add(userResponseDto);
		}
		
		return userResponseDtos;
	}

	
	/*
	 * This method adds a new user to the database.
	 * @param user The user to be added.
	 * @return Optional containing the added user if successful.
	 * @throws InCompleteUserDetailsException If any required user details are missing.
	 * @throws UserAlreadyExistException If a user with the same email already exists.
	 */
	@Override
	public Optional<User> addUser(User user) throws InCompleteUserDetailsException, UserAlreadyExistException {
		if(user.getName() == null || user.getEmail()==null || user.getPassword() == null ||
				user.getProfile()==null ||user.getRole()==null)  {
			throw new InCompleteUserDetailsException("User details are incomplete");
		}
		if(userRepository.findByEmail(user.getEmail()) != null) {
			throw new UserAlreadyExistException("User with email " + user.getEmail() + " already exists");
		}
		return Optional.of(userRepository.save(user));
	}
	
/*
	 * This method checks if the provided user credentials are valid for login.
	 * @param user The user containing email and password for login.
	 * @return true if login is successful, false otherwise.
	 */
	@Override
	public boolean login(UserRequestDto user) {
		Optional<User> existingUser = userRepository.findUserByEmailAndPassword(user.getEmail(), user.getPassword());
		if(existingUser.isEmpty()) {
			return false;
		}
		return true;
		
	}
	
 	/*
	 * This method retrieves a user by their user ID.
	 * @param userId The ID of the user to be retrieved.
	 * @return Optional containing the user if found.
	 * @throws UserNotFoundException If no user with the given ID is found.
	 */

	@Override
	public Optional<User> getUserByUserId(int userId) throws UserNotFoundException {
		Optional<User> user = userRepository.findById(userId);
		if(user.isPresent()) {
			return user;
		}
		throw new UserNotFoundException("User with id " + userId + " not found");
		
	}
	
	
	/*
	 * This method retrieves issues assigned to a user by their user ID.
	 * @param userId The ID of the user whose issues are to be retrieved.
	 * @return List of issues assigned to the user.
	 * @throws UserNotFoundException If no user with the given ID is found.
	 */

	@Override
	public List<IssueDto> getIssuesByUserId(int userId)
	        throws UserNotFoundException {

	    Optional<User> user = userRepository.findById(userId);

	    if (user.isEmpty()) {
	        throw new UserNotFoundException(
	                "User with id " + userId + " not found");
	    }

	    return issueFeign.getIssuesByAssigneeId(userId);
	}
	
	
	/*
	 * This method retrieves issues assigned to a user by their username.
	 * @param username The username of the user whose issues are to be retrieved.
	 * @return List of issues assigned to the user.
	 * @throws UserNotFoundException If no user with the given username is found.
	 */
	          
	@Override
	public List<IssueDto> getIssuesByUsername(String username)
	        throws UserNotFoundException {

	    User user = userRepository.findByName(username);

	    if (user == null) {
	        throw new UserNotFoundException(
	                "User with username " + username + " not found");
	    }

	    return issueFeign.getIssuesByAssigneeId(user.getUserId());
	}
	

@Override
	public List<ProjectDto> getProjectsByUserId(int userId)
	        throws UserNotFoundException {

	    Optional<User> user = userRepository.findById(userId);

	    if (user.isEmpty()) {
	        throw new UserNotFoundException(
	                "User with id " + userId + " not found");
	    }

	    String url =
	            "http://project-service/projects/owner/" + userId;

	    ProjectDto[] projects = restTemplate.getForObject(url, ProjectDto[].class);

	    return Arrays.asList(projects);
	}







}
