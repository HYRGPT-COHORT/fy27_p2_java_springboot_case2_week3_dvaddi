package com.deloitte.product.dto;


import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

/**
 * Data Transfer Object (DTO) representing an issue.
 */
public class IssueDto {

    private Integer issueId;
    private int assigneeId;
    private Date createdOn;
    private Date lastUpdated;
    private int projectId;
    private String description;
    private String summary;
    private String priority;
    private String status;
    private int createdBy;
    private String sprint;
    private int storyPoint;
    private String tags;
}