package com.deloitte.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.product.entity.Project;
/**
 * Repository interface for managing Project entities.
 * This interface extends JpaRepository, providing CRUD operations and custom query methods for Project entities.
 */
public interface ProjectRepo extends JpaRepository<Project, Integer> {
	/**
	 * Checks if a project with the specified name exists in the repository.
	 */
	boolean existsByProjectName(String projectName);

	
	/**
	 * Finds a list of projects owned by the specified owner ID.
	 */
	List<Project> findByProjectOwner(int ownerId);
	
	/**
	 * Finds a project by its name.
	 */
	Project findByProjectName(String projectName);
}
