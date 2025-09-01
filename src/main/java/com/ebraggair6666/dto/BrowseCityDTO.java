package com.ebraggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCityDTO {

	private Integer ownerId;

	private Integer cityId;

	private Integer cityStatus;
	
	private Integer nextOrPrevious;
}

