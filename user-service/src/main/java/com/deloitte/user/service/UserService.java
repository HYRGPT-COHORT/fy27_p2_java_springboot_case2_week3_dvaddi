package com.deloitte.user.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.user.dto.IssueDto;
import com.deloitte.user.dto.ProjectDto;
import com.deloitte.user.dto.UserRequestDto;
import com.deloitte.user.dto.UserResponseDto;
import com.deloitte.user.entity.User;
import com.deloitte.user.exception.InCompleteUserDetailsException;
import com.deloitte.user.exception.UserAlreadyExistException;
import com.deloitte.user.exception.UserNotFoundException;
/**
 * UserService interface defines the methods for user-related operations.
 */
public interface UserService {
	public List<UserResponseDto> getAllUsers();
	public Optional<User> addUser(User user) throws InCompleteUserDetailsException, UserAlreadyExistException;
	public boolean login(UserRequestDto user);
	public Optional<User> getUserByUserId(int userId) throws UserNotFoundException;
	List<IssueDto> getIssuesByUserId(int userId) throws UserNotFoundException;
	List<IssueDto> getIssuesByUsername(String username) throws UserNotFoundException; 
	List<ProjectDto> getProjectsByUserId(int userId) throws UserNotFoundException;


	
}
