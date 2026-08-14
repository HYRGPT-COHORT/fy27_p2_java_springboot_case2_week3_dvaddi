package com.deloitte.issue.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.issue.entity.Issue;

@Repository
public interface IssueRepo extends JpaRepository<Issue, Integer> {
	List<Issue> findByProjectId(int projectId);

    List<Issue> findByAssigneeId(int assigneeId);
}