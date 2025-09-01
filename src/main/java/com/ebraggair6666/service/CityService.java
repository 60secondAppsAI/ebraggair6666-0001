package com.ebraggair6666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggair6666.domain.City;
import com.ebraggair6666.dto.CityDTO;
import com.ebraggair6666.dto.CitySearchDTO;
import com.ebraggair6666.dto.CityPageDTO;
import com.ebraggair6666.dto.CityConvertCriteriaDTO;
import com.ebraggair6666.service.GenericService;
import com.ebraggair6666.dto.common.RequestDTO;
import com.ebraggair6666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CityService extends GenericService<City, Integer> {

	List<City> findAll();

	ResultDTO addCity(CityDTO cityDTO, RequestDTO requestDTO);

	ResultDTO updateCity(CityDTO cityDTO, RequestDTO requestDTO);

    Page<City> getAllCitys(Pageable pageable);

    Page<City> getAllCitys(Specification<City> spec, Pageable pageable);

	ResponseEntity<CityPageDTO> getCitys(CitySearchDTO citySearchDTO);
	
	List<CityDTO> convertCitysToCityDTOs(List<City> citys, CityConvertCriteriaDTO convertCriteria);

	CityDTO getCityDTOById(Integer cityId);



	
}
