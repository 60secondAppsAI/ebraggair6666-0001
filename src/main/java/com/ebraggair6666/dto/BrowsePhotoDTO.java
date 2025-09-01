package com.ebraggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePhotoDTO {

	private Integer ownerId;

	private Integer photoId;

	private Integer photoStatus;
	
	private Integer nextOrPrevious;
}

