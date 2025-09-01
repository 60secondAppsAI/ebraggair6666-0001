package com.ebraggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseHostResponseDTO {

	private Integer ownerId;

	private Integer hostResponseId;

	private Integer hostResponseStatus;
	
	private Integer nextOrPrevious;
}

