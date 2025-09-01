package com.ebraggair6666.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.ebraggair6666.dao.GenericDAO;
import com.ebraggair6666.service.GenericService;
import com.ebraggair6666.service.impl.GenericServiceImpl;
import com.ebraggair6666.dao.TripDAO;
import com.ebraggair6666.domain.Trip;
import com.ebraggair6666.dto.TripDTO;
import com.ebraggair6666.dto.TripSearchDTO;
import com.ebraggair6666.dto.TripPageDTO;
import com.ebraggair6666.dto.TripConvertCriteriaDTO;
import com.ebraggair6666.dto.common.RequestDTO;
import com.ebraggair6666.dto.common.ResultDTO;
import com.ebraggair6666.service.TripService;
import com.ebraggair6666.util.ControllerUtils;


@Service
public class TripServiceImpl extends GenericServiceImpl<Trip, Integer> implements TripService {

    private final static Logger logger = LoggerFactory.getLogger(TripServiceImpl.class);

	@Autowired
	TripDAO tripDao;

	

	@Override
	public GenericDAO<Trip, Integer> getDAO() {
		return (GenericDAO<Trip, Integer>) tripDao;
	}
	
	public List<Trip> findAll () {
		List<Trip> trips = tripDao.findAll();
		
		return trips;	
		
	}

	public ResultDTO addTrip(TripDTO tripDTO, RequestDTO requestDTO) {

		Trip trip = new Trip();

		trip.setTripId(tripDTO.getTripId());

		trip.setDestination(tripDTO.getDestination());

		trip.setTripStartDate(tripDTO.getTripStartDate());

		trip.setTripEndDate(tripDTO.getTripEndDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		trip = tripDao.save(trip);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Trip> getAllTrips(Pageable pageable) {
		return tripDao.findAll(pageable);
	}

	public Page<Trip> getAllTrips(Specification<Trip> spec, Pageable pageable) {
		return tripDao.findAll(spec, pageable);
	}

	public ResponseEntity<TripPageDTO> getTrips(TripSearchDTO tripSearchDTO) {
	
			Integer tripId = tripSearchDTO.getTripId(); 
 			String destination = tripSearchDTO.getDestination(); 
 			Date tripStartDate = tripSearchDTO.getTripStartDate();
 			Date tripEndDate = tripSearchDTO.getTripEndDate();
 			String sortBy = tripSearchDTO.getSortBy();
			String sortOrder = tripSearchDTO.getSortOrder();
			String searchQuery = tripSearchDTO.getSearchQuery();
			Integer page = tripSearchDTO.getPage();
			Integer size = tripSearchDTO.getSize();

	        Specification<Trip> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, tripId, "tripId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, destination, "destination"); 
			
			spec = ControllerUtils.andIfNecessary(spec, tripStartDate, "tripStartDate");
			
			spec = ControllerUtils.andIfNecessary(spec, tripEndDate, "tripEndDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("destination")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Trip> trips = this.getAllTrips(spec, pageable);
		
		//System.out.println(String.valueOf(trips.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(trips.getTotalPages()));
		
		List<Trip> tripsList = trips.getContent();
		
		TripConvertCriteriaDTO convertCriteria = new TripConvertCriteriaDTO();
		List<TripDTO> tripDTOs = this.convertTripsToTripDTOs(tripsList,convertCriteria);
		
		TripPageDTO tripPageDTO = new TripPageDTO();
		tripPageDTO.setTrips(tripDTOs);
		tripPageDTO.setTotalElements(trips.getTotalElements());
		return ResponseEntity.ok(tripPageDTO);
	}

	public List<TripDTO> convertTripsToTripDTOs(List<Trip> trips, TripConvertCriteriaDTO convertCriteria) {
		
		List<TripDTO> tripDTOs = new ArrayList<TripDTO>();
		
		for (Trip trip : trips) {
			tripDTOs.add(convertTripToTripDTO(trip,convertCriteria));
		}
		
		return tripDTOs;

	}
	
	public TripDTO convertTripToTripDTO(Trip trip, TripConvertCriteriaDTO convertCriteria) {
		
		TripDTO tripDTO = new TripDTO();

		tripDTO.setTripId(trip.getTripId());

		tripDTO.setDestination(trip.getDestination());

		tripDTO.setTripStartDate(trip.getTripStartDate());

		tripDTO.setTripEndDate(trip.getTripEndDate());
		
		return tripDTO;
	}

	public ResultDTO updateTrip(TripDTO tripDTO, RequestDTO requestDTO) {
		
		Trip trip = tripDao.getById(tripDTO.getTripId());
		
		trip.setTripId(ControllerUtils.setValue(trip.getTripId(), tripDTO.getTripId()));
		
		trip.setDestination(ControllerUtils.setValue(trip.getDestination(), tripDTO.getDestination()));
		
		trip.setTripStartDate(ControllerUtils.setValue(trip.getTripStartDate(), tripDTO.getTripStartDate()));
		
		trip.setTripEndDate(ControllerUtils.setValue(trip.getTripEndDate(), tripDTO.getTripEndDate()));

        trip = tripDao.save(trip);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TripDTO getTripDTOById(Integer tripId) {
	
		Trip trip = tripDao.getById(tripId);
		
		TripConvertCriteriaDTO convertCriteria = new TripConvertCriteriaDTO();
		return(this.convertTripToTripDTO(trip,convertCriteria));
	}

}
