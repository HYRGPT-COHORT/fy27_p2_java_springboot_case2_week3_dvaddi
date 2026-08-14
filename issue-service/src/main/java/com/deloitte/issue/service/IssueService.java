package com.deloitte.issue.service;

import java.util.List;

import com.deloitte.issue.dto.IssueDto;
import com.deloitte.issue.entity.Issue;

public interface IssueService {
	Issue createIssue(Issue issue);

    List<Issue> getAllIssues();

    Issue getIssueById(int issueId);
    
    List<Issue> getIssuesByProjectId(int projectId);

    List<Issue> getIssuesByAssigneeId(int assigneeId);
    
    Issue updateIssue(int issueId, IssueDto issueDto);
    
    List<Issue> getIssuesByOwnerId(int ownerId);

}
