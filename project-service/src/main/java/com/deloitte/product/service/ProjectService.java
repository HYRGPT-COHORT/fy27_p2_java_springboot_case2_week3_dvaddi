package com.deloitte.product.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.product.dto.IssueDto;
import com.deloitte.product.dto.ProjectDto;
import com.deloitte.product.entity.Project;
import com.deloitte.product.exception.OwnerIdNotFoundException;
import com.deloitte.product.exception.ProjectAlreadyAssignedException;
import com.deloitte.product.exception.ProjectNotFoundException;
/**
 * Service interface for managing projects.
 * This interface defines methods for adding, retrieving, updating, and deleting projects,
 * as well as retrieving issues associated with projects.
 */
public interface ProjectService {
	
	public Optional<Project> getProjectById(Integer id) throws ProjectNotFoundException;
	
	public List<Project> getProjectByOwnerId(int ownerId);
	
	public List<Project> getAllProjects();
	
	public Project updateProjectById(Integer id,ProjectDto p) throws ProjectNotFoundException;
	
	public Optional<Project> addProject(Project project) throws OwnerIdNotFoundException, ProjectAlreadyAssignedException;
	
	public boolean deleteProjectById(Integer id) throws ProjectNotFoundException;
	
	List<IssueDto> getIssuesByProjectId(int projectId) throws ProjectNotFoundException;
	
	List<IssueDto> getIssuesByProjectName(String projectName) throws ProjectNotFoundException;


}
