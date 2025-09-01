package com.ebraggair6666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggair6666.domain.Trip;
import com.ebraggair6666.dto.TripDTO;
import com.ebraggair6666.dto.TripSearchDTO;
import com.ebraggair6666.dto.TripPageDTO;
import com.ebraggair6666.dto.TripConvertCriteriaDTO;
import com.ebraggair6666.service.GenericService;
import com.ebraggair6666.dto.common.RequestDTO;
import com.ebraggair6666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TripService extends GenericService<Trip, Integer> {

	List<Trip> findAll();

	ResultDTO addTrip(TripDTO tripDTO, RequestDTO requestDTO);

	ResultDTO updateTrip(TripDTO tripDTO, RequestDTO requestDTO);

    Page<Trip> getAllTrips(Pageable pageable);

    Page<Trip> getAllTrips(Specification<Trip> spec, Pageable pageable);

	ResponseEntity<TripPageDTO> getTrips(TripSearchDTO tripSearchDTO);
	
	List<TripDTO> convertTripsToTripDTOs(List<Trip> trips, TripConvertCriteriaDTO convertCriteria);

	TripDTO getTripDTOById(Integer tripId);



	
}
