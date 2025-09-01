package com.ebraggair6666.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TripSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer tripId;
	
	private String destination;
	
	private Date tripStartDate;
	
	private Date tripEndDate;
	
}
