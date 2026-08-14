package com.deloitte.issue.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.issue.dto.ProjectDto;


/**
 * Feign client interface for interacting with the Project Service.
 * This interface defines methods for retrieving project information from the Project Service.
 */
@FeignClient(name = "project-service")
public interface ProjectFeign {
	@GetMapping("/projects/{projectId}")
	public ResponseEntity<ProjectDto> getProjectById(@PathVariable int projectId);
	@GetMapping("/projects/owner/{ownerId}")
	public ResponseEntity<List<ProjectDto>> getProjectsByOwnerId(
	        @PathVariable int ownerId);
	
}
