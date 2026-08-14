package com.deloitte.issue.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.issue.client.ProjectFeign;
import com.deloitte.issue.client.UserFeign;
import com.deloitte.issue.dto.IssueDto;
import com.deloitte.issue.dto.ProjectDto;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.exception.AssigneeIdNotFoundException;
import com.deloitte.issue.exception.IssueNotFoundException;
import com.deloitte.issue.exception.ProjectIdNotFoundException;
import com.deloitte.issue.repository.IssueRepo;

import feign.FeignException;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRepo issueRepo;
    private final UserFeign userFeign;
    private final ProjectFeign projectFeign;

    public IssueServiceImpl(
            IssueRepo issueRepo,
            UserFeign userFeign,
            ProjectFeign projectFeign) {

        this.issueRepo = issueRepo;
        this.userFeign = userFeign;
        this.projectFeign = projectFeign;
    }
    
    @Override
    public Issue createIssue(Issue issue) {

        // 1. Check whether project exists
        ResponseEntity<ProjectDto> projectResponse;

        try {
            projectResponse =
                    projectFeign.getProjectById(issue.getProjectId());

        } catch (FeignException.NotFound e) {

            throw new ProjectIdNotFoundException(
                    "Project with id "
                    + issue.getProjectId()
                    + " not found");
        }

        ProjectDto project = projectResponse.getBody();

        // 2. Check whether creator exists
        try {
            userFeign.getUserByUserId(issue.getCreatedBy());

        } catch (FeignException.NotFound e) {

            throw new AssigneeIdNotFoundException(
                    "User with id "
                    + issue.getCreatedBy()
                    + " not found");
        }

        // 3. Check whether creator is the project owner
        if (project.getProjectOwner() != issue.getCreatedBy()) {

            throw new AssigneeIdNotFoundException(
                    "User with id "
                    + issue.getCreatedBy()
                    + " is not the owner of project with id "
                    + issue.getProjectId());
        }

        // 4. Check whether assignee exists
        try {
            userFeign.getUserByUserId(issue.getAssigneeId());

        } catch (FeignException.NotFound e) {

            throw new AssigneeIdNotFoundException(
                    "User with id "
                    + issue.getAssigneeId()
                    + " not found");
        }

        // 5. Set dates
        Date currentDate = new Date();

        issue.setCreatedOn(currentDate);
        issue.setLastUpdated(currentDate);

        // 6. Save issue
        return issueRepo.save(issue);
    }
//    @Override
//    public Issue createIssue(Issue issue) {
//
//        projectFeign.getProjectById(issue.getProjectId());
//
//        userFeign.getUserByUserId(issue.getAssigneeId());
//
//        Date currentDate = new Date();
//
//        issue.setCreatedOn(currentDate);
//        issue.setLastUpdated(currentDate);
//
//        return issueRepo.save(issue);
//    }

    @Override
    public List<Issue> getAllIssues() {
        return issueRepo.findAll();
    }

    @Override
    public Issue getIssueById(int issueId)
            throws IssueNotFoundException {

        Optional<Issue> issue = issueRepo.findById(issueId);

        if (issue.isPresent()) {
            return issue.get();
        }

        throw new IssueNotFoundException("Issue with id " + issueId + " not found");
    }
    @Override
    public List<Issue> getIssuesByProjectId(int projectId) {
        return issueRepo.findByProjectId(projectId);
    }

    @Override
    public List<Issue> getIssuesByAssigneeId(int assigneeId) {
        return issueRepo.findByAssigneeId(assigneeId);
    }
    
    @Override
    public Issue updateIssue(int issueId, IssueDto issueDto)
            throws IssueNotFoundException {

        Optional<Issue> existingIssue = issueRepo.findById(issueId);

        if (existingIssue.isEmpty()) {
            throw new IssueNotFoundException(
                    "Issue with id " + issueId + " not found");
        }

        Issue issue = existingIssue.get();

        // Update assignee if provided
        if (issueDto.getAssigneeId() != null) {

            try {
                userFeign.getUserByUserId(issueDto.getAssigneeId());

            } catch (FeignException.NotFound e) {

                throw new AssigneeIdNotFoundException(
                        "User with id "
                        + issueDto.getAssigneeId()
                        + " not found");
            }

            issue.setAssigneeId(issueDto.getAssigneeId());
        }

        // Update status if provided
        if (issueDto.getStatus() != null) {
            issue.setStatus(issueDto.getStatus());
        }

        // Update last updated date
        issue.setLastUpdated(new Date());

        return issueRepo.save(issue);
    }
    
    @Override
    public List<Issue> getIssuesByOwnerId(int ownerId) {

        ResponseEntity<List<ProjectDto>> response = projectFeign.getProjectsByOwnerId(ownerId);

        List<ProjectDto> projects = response.getBody();

        List<Issue> issues = new ArrayList<>();

        for (ProjectDto project : projects) {

            List<Issue> projectIssues =
                    issueRepo.findByProjectId(project.getProjectId());

            issues.addAll(projectIssues);
        }

        return issues;
    }




}
