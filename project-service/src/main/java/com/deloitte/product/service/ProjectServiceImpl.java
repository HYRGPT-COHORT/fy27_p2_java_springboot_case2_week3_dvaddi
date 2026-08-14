package com.deloitte.product.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.product.client.IssueFeign;
import com.deloitte.product.client.UserFeign;
import com.deloitte.product.dto.IssueDto;
import com.deloitte.product.dto.ProjectDto;
import com.deloitte.product.dto.UserDto;
import com.deloitte.product.entity.Project;
import com.deloitte.product.exception.OwnerIdNotFoundException;
import com.deloitte.product.exception.ProjectAlreadyAssignedException;
import com.deloitte.product.exception.ProjectNotFoundException;
import com.deloitte.product.repository.ProjectRepo;

/**
 * Implementation of the ProjectService interface.
 * This service provides methods to manage projects, including adding, retrieving,
 * updating, and deleting projects, as well as retrieving issues associated with projects.
 */
@Service
public class ProjectServiceImpl implements ProjectService {
	
	private final UserFeign userFeign;
	private final IssueFeign issueFeign;
	private final ProjectRepo projectRepo;
	ProjectServiceImpl(ProjectRepo projectRepo, UserFeign userFeign, IssueFeign issueFeign){
		this.userFeign = userFeign;
		this.projectRepo = projectRepo;
		this.issueFeign = issueFeign;
	}
	
	/**
	 * Adds a new project to the repository.
	 *
	 * @return An Optional containing the added project if successful.
	 * @throws OwnerIdNotFoundException If the owner ID is not valid.
	 * @throws ProjectAlreadyAssignedException If a project with the same name already exists.
	 */
	@Override
	public Optional<Project> addProject(Project project) 
	throws OwnerIdNotFoundException, ProjectAlreadyAssignedException {
		
		if(projectRepo.existsByProjectName(project.getProjectName())) {
			throw new ProjectAlreadyAssignedException("Project with name " + project.getProjectName() + " already exists");
		}
		

		ResponseEntity<UserDto> currentUser = userFeign.getUserByUserId(project.getProjectOwner());
		
		if(currentUser.getBody().getRole().equalsIgnoreCase("projectOwner")) {
			return Optional.of(projectRepo.save(project));
		
		
			
		}
		throw new OwnerIdNotFoundException("Owner Id is not valid");
	
}
	
	/**
	 * Retrieves a project by its ID.
	 *
	 * @return An Optional containing the project if found.
	 * @throws ProjectNotFoundException If no project with the given ID is found.
	 */
	
	@Override
	public Optional<Project> getProjectById(Integer id) throws ProjectNotFoundException {
		
		Optional<Project> project = projectRepo.findById(id);
		if(project.isPresent()) {
			return project;
		}
		throw new ProjectNotFoundException("Project with id " + id + " not found");
	}

	/**
	 * Retrieves a list of projects owned by a specific owner.
	 *
	 * @return A list of projects owned by the specified owner.
	 */
	@Override
	public List<Project> getProjectByOwnerId(int ownerId) {
		// TODO Auto-generated method stub
		return projectRepo.findByProjectOwner(ownerId);
	}

	/**
	 * Retrieves a list of all projects in the repository.
	 *
	 * @return A list of all projects.
	 */
	@Override
	public List<Project> getAllProjects() {
		return projectRepo.findAll();
	}

	

/**
	 * Deletes a project by its ID.
	 * @return true if the project was successfully deleted.
	 * @throws ProjectNotFoundException If no project with the given ID is found.
	 */
	@Override
	public boolean deleteProjectById(Integer id) 
	throws ProjectNotFoundException{
		Optional<Project> existing = projectRepo.findById(id);
		if(existing.isPresent()) {
			projectRepo.delete(existing.get());
			return true;
		}
		throw new ProjectNotFoundException("Project with id " + id + " not found");
	}
	
	
	
/**
	 * Updates a project by its ID with the provided project data.
	 *
	 *
	 * @return The updated project.
	 * @throws ProjectNotFoundException If no project with the given ID is found.
	 */

	@Override
	public Project updateProjectById(Integer id, ProjectDto p)
	        throws ProjectNotFoundException {

	    Optional<Project> existingProject = projectRepo.findById(id);

	    if (existingProject.isEmpty()) {
	        throw new ProjectNotFoundException(
	            "Project with id: " + id + " not found"
	        );
	    }

	    Project existing = existingProject.get();

	    if (p.getProjectName() != null) {
	        existing.setProjectName(p.getProjectName());
	    }

	    if (p.getStartDate() != null) {
	        existing.setStartDate(p.getStartDate());
	    }

	    if (p.getEndDate() != null) {
	        existing.setEndDate(p.getEndDate());
	    }

	    return projectRepo.save(existing);
	}
	
	/**
	 * Retrieves a list of issues associated with a specific project ID.
	 * @throws ProjectNotFoundException If no project with the given ID is found.
	 */
	@Override
	public List<IssueDto> getIssuesByProjectId(int projectId)
	        throws ProjectNotFoundException {

	    Optional<Project> project = projectRepo.findById(projectId);

	    if (project.isEmpty()) {
	        throw new ProjectNotFoundException(
	                "Project with id " + projectId + " not found");
	    }

	    return issueFeign.getIssuesByProjectId(projectId);
	}
	
	/**
	 * Retrieves a list of issues associated with a specific project name.
	 * @throws ProjectNotFoundException If no project with the given name is found.
	 */
	@Override
	public List<IssueDto> getIssuesByProjectName(String projectName)
	        throws ProjectNotFoundException {

	    Project project = projectRepo.findByProjectName(projectName);

	    if (project == null) {
	        throw new ProjectNotFoundException(
	                "Project with name " + projectName + " not found");
	    }

	    return issueFeign.getIssuesByProjectId(project.getProjectId());
	}


}
