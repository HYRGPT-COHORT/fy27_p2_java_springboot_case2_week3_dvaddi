package com.deloitte.issue.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDto {

    private int projectId;
    private String projectName;
    private int projectOwner;
    private Date startDate;
    private Date endDate;
}