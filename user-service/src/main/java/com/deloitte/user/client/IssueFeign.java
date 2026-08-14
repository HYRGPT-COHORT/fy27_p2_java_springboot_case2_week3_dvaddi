package com.deloitte.user.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.user.dto.IssueDto;
/**
 * Feign client interface for interacting with the Issue Service.
 */

@FeignClient(name = "issue-service")
public interface IssueFeign {

    @GetMapping("/issues/assignee/{assigneeId}")
    public List<IssueDto> getIssuesByAssigneeId(
            @PathVariable int assigneeId);
}