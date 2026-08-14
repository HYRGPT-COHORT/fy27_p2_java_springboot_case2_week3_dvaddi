package com.deloitte.product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.product.dto.IssueDto;
import com.deloitte.product.dto.ProjectDto;
import com.deloitte.product.entity.Project;
import com.deloitte.product.exception.OwnerIdNotFoundException;
import com.deloitte.product.exception.ProjectAlreadyAssignedException;
import com.deloitte.product.exception.ProjectNotFoundException;
import com.deloitte.product.service.ProjectService;


@RestController
@RequestMapping("/projects")
public class ProjectController {
	/**
	 * The ProjectService instance used for project-related operations.
	 */
	ProjectService projectService;
	ProjectController(ProjectService projectService){
		this.projectService = projectService;
	}
	
	/**
	 * Retrieves all projects.
	 *
	 * @return ResponseEntity containing the list of all projects.
	 */
	@GetMapping()
	public ResponseEntity<?> getAllProjects(){
		return ResponseEntity.ok().body(projectService.getAllProjects());
	}
	
	
	/**
	 * Adds a new project.
	 *
	 * @param project The project to be added.
	 * @return ResponseEntity containing the added project.
	 * @throws OwnerIdNotFoundException If the owner ID is not found.
	 * @throws ProjectAlreadyAssignedException If the project is already assigned.
	 */
	@PostMapping()
	public ResponseEntity<?> addProject(@RequestBody Project project) 
			throws OwnerIdNotFoundException, ProjectAlreadyAssignedException {
		
		return ResponseEntity.ok().body(projectService.addProject(project));
	}
	
	/**
	 * Retrieves a project by its ID.
	 *
	 * @param projectId The ID of the project to be retrieved.
	 * @return ResponseEntity containing the project with the specified ID.
	 * @throws ProjectNotFoundException If the project with the specified ID is not found.
	 */
	@GetMapping("/{projectId}")
	public ResponseEntity<?> getProjectById(@PathVariable int projectId) 
			throws ProjectNotFoundException {
		
		return ResponseEntity.ok().body(projectService.getProjectById(projectId));
	}
	
	
	/**
	 * Updates a project by its ID.
	 *
	 * @param projectId The ID of the project to be updated.
	 * @param project The updated project data.
	 * @return ResponseEntity containing the updated project.
	 * @throws ProjectNotFoundException If the project with the specified ID is not found.
	 */
	@PutMapping("/{projectId}")
	public ResponseEntity<?> updateProjectById(@PathVariable int projectId, @RequestBody ProjectDto project) 
			throws ProjectNotFoundException {
		
		return ResponseEntity.ok().body(projectService.updateProjectById(projectId, project));
	}
	
	
	/**
	 * Deletes a project by its ID.
	 *
	 * @param projectId The ID of the project to be deleted.
	 * @return ResponseEntity indicating the result of the deletion operation.
	 * @throws ProjectNotFoundException If the project with the specified ID is not found.
	 */
	@DeleteMapping("/{projectId}")
	public ResponseEntity<?> deleteProjectById(@PathVariable int projectId) 
			throws ProjectNotFoundException{
		if(projectService.deleteProjectById(projectId)) {
			return ResponseEntity.ok().body("Deleted Successfully");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Deletion failed");
	}
	
	
	/**
	 * Retrieves a list of issues associated with a specific project ID.
	 *
	 * @param projectId The ID of the project for which to retrieve issues.
	 * @return A ResponseEntity containing the list of issues and an HTTP status code.
	 * @throws ProjectNotFoundException If the project with the specified ID is not found.
	 */
	@GetMapping("/{projectId}/issues")
	public ResponseEntity<List<IssueDto>> getIssuesByProjectId(
	        @PathVariable int projectId) throws ProjectNotFoundException {

	    List<IssueDto> issues =
	            projectService.getIssuesByProjectId(projectId);

	    return new ResponseEntity<>(issues, HttpStatus.OK);
	}
	
	
	
	/**
	 * Retrieves a list of issues associated with a specific project name.
	 *
	 * @param projectName The name of the project for which to retrieve issues.
	 * @return A ResponseEntity containing the list of issues and an HTTP status code.
	 * @throws ProjectNotFoundException If the project with the specified name is not found.
	 */
	@GetMapping("/projectName/{projectName}/issues")
	public ResponseEntity<List<IssueDto>> getIssuesByProjectName(
	        @PathVariable String projectName) throws ProjectNotFoundException {

	    List<IssueDto> issues =
	            projectService.getIssuesByProjectName(projectName);

	    return new ResponseEntity<>(issues, HttpStatus.OK);
	}
	
	
	/**
	 * Retrieves a list of projects associated with a specific owner ID.
	 *
	 * @param ownerId The ID of the owner for which to retrieve projects.
	 * @return A ResponseEntity containing the list of projects and an HTTP status code.
	 */
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<Project>> getProjectByOwnerId(
	        @PathVariable int ownerId) {

	    List<Project> projects =
	            projectService.getProjectByOwnerId(ownerId);

	    return new ResponseEntity<>(projects, HttpStatus.OK);
	}
	
	
	
}
