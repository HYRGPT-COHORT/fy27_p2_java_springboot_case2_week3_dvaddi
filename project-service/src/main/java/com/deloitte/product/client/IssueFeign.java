package com.deloitte.product.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.product.dto.IssueDto;
/**
 * Feign client interface for communicating with the Issue Service.
 * This interface defines methods for retrieving issues associated with a specific project.
 */
@FeignClient(name = "issue-service")
public interface IssueFeign {

	/**
	 * Retrieves a list of issues associated with the specified project ID.
	 */
    @GetMapping("/issues/project/{projectId}")
    public List<IssueDto> getIssuesByProjectId(
            @PathVariable int projectId);
}