package com.deloitte.user.dto;

import java.sql.Date;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor



public class ProjectDto {

		private Integer projectId;
		private String projectName;
		private int projectOwner;
		private Date startDate;
		private Date endDate;
}
