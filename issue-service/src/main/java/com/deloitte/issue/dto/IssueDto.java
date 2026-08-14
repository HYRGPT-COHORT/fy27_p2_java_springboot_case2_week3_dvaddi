package com.deloitte.issue.dto;

import com.deloitte.issue.entity.Status;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class IssueDto {

    private Integer assigneeId;
    private Status status;
}