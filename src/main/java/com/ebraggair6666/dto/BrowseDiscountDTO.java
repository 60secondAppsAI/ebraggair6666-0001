package com.ebraggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseDiscountDTO {

	private Integer ownerId;

	private Integer discountId;

	private Integer discountStatus;
	
	private Integer nextOrPrevious;
}

