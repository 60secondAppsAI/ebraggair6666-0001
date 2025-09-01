package com.ebraggair6666.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.ebraggair6666.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.ebraggair6666.domain.Trip;
import com.ebraggair6666.dto.TripDTO;
import com.ebraggair6666.dto.TripSearchDTO;
import com.ebraggair6666.dto.TripPageDTO;
import com.ebraggair6666.service.TripService;
import com.ebraggair6666.dto.common.RequestDTO;
import com.ebraggair6666.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/trip")
@RestController
public class TripController {

	private final static Logger logger = LoggerFactory.getLogger(TripController.class);

	@Autowired
	TripService tripService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Trip> getAll() {

		List<Trip> trips = tripService.findAll();
		
		return trips;	
	}

	@GetMapping(value = "/{tripId}")
	@ResponseBody
	public TripDTO getTrip(@PathVariable Integer tripId) {
		
		return (tripService.getTripDTOById(tripId));
	}

 	@RequestMapping(value = "/addTrip", method = RequestMethod.POST)
	public ResponseEntity<?> addTrip(@RequestBody TripDTO tripDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = tripService.addTrip(tripDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/trips")
	public ResponseEntity<TripPageDTO> getTrips(TripSearchDTO tripSearchDTO) {
 
		return tripService.getTrips(tripSearchDTO);
	}	

	@RequestMapping(value = "/updateTrip", method = RequestMethod.POST)
	public ResponseEntity<?> updateTrip(@RequestBody TripDTO tripDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = tripService.updateTrip(tripDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
