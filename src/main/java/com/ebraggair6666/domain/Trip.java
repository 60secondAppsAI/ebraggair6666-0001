package com.ebraggair6666.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="trips")
@Getter @Setter @NoArgsConstructor
public class Trip {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="trip_id")
	private Integer tripId;
    
  	@Column(name="destination")
	private String destination;
    
  	@Column(name="trip_start_date")
	private Date tripStartDate;
    
  	@Column(name="trip_end_date")
	private Date tripEndDate;
    

}
