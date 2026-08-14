package com.deloitte.issue.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.issue.dto.IssueDto;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.service.IssueService;

@RestController
@RequestMapping("/issues")
/**
 * Controller class for managing issues.
 * This class provides RESTful endpoints for creating, retrieving, and updating issues.
 */
public class IssueController {
/**
	 * The IssueService instance used for issue-related operations.
	 */
    private final IssueService issueService;

    /**
	 * Constructs an IssueController with the specified IssueService.
	 */
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    
   
    /*
     * Handles the creation of a new issue.
     */
    @PostMapping
    public ResponseEntity<Issue> createIssue(@RequestBody Issue issue) {

        Issue savedIssue = issueService.createIssue(issue);

        return new ResponseEntity<>(savedIssue, HttpStatus.CREATED);
    }
   

    /*
	 * Retrieves a list of all issues.
	 */
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {

        List<Issue> issues = issueService.getAllIssues();

        return new ResponseEntity<>(issues, HttpStatus.OK);
    }

    
    /*
     * Retrieves an issue by its ID.
     */
    @GetMapping("/{issueId}")
    public ResponseEntity<Issue> getIssueById(
            @PathVariable int issueId) {

        Issue issue = issueService.getIssueById(issueId);

        return new ResponseEntity<>(issue, HttpStatus.OK);
    }
    
    
    /*
	 * Updates an existing issue by its ID.
	 */
    
    @PutMapping("/{issueId}")
    
    public ResponseEntity<Issue> updateIssue(
            @PathVariable int issueId,
            @RequestBody IssueDto issueDto) {

        Issue updatedIssue =
                issueService.updateIssue(issueId, issueDto);

        return new ResponseEntity<>(
                updatedIssue,
                HttpStatus.OK);
    }

    
    /*
     * Retrieves a list of issues associated with a specific project ID.
     */
    
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>> getIssuesByProjectId(
            @PathVariable int projectId) {

        List<Issue> issues =
                issueService.getIssuesByProjectId(projectId);

        return new ResponseEntity<>(issues, HttpStatus.OK);
    }

    
    /*
	 * Retrieves a list of issues associated with a specific assignee ID.
	 */
   
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<Issue>> getIssuesByAssigneeId(
            @PathVariable int assigneeId) {

        List<Issue> issues =
                issueService.getIssuesByAssigneeId(assigneeId);

        return new ResponseEntity<>(issues, HttpStatus.OK);
    }
    
    /**
	 * Retrieves a list of issues associated with a specific owner ID.
	 *
	 * @param ownerId The ID of the owner for which to retrieve issues.
	 * @return A ResponseEntity containing the list of issues and an HTTP status code.
	 */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Issue>> getIssuesByOwnerId(
            @PathVariable int ownerId) {

        List<Issue> issues =
                issueService.getIssuesByOwnerId(ownerId);

        return new ResponseEntity<>(issues, HttpStatus.OK);
    }
    
    
}