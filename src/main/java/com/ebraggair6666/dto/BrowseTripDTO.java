package com.ebraggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseTripDTO {

	private Integer ownerId;

	private Integer tripId;

	private Integer tripStatus;
	
	private Integer nextOrPrevious;
}

