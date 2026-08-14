package com.deloitte.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.user.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	User findByEmail(String email);
	Optional<User> findUserByEmailAndPassword(String email, String password);
	User findByName(String name);
	

	
}
