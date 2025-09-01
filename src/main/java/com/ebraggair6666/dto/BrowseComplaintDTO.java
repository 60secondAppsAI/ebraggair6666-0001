package com.ebraggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseComplaintDTO {

	private Integer ownerId;

	private Integer complaintId;

	private Integer complaintStatus;
	
	private Integer nextOrPrevious;
}

