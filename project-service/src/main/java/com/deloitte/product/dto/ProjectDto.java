package com.deloitte.product.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
/**
 * Data Transfer Object (DTO) representing a project.
 */
public class ProjectDto {
	private String projectName;
	private Date startDate;
	private Date endDate;
}
