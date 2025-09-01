package com.ebraggair6666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggair6666.domain.HostResponse;
import com.ebraggair6666.dto.HostResponseDTO;
import com.ebraggair6666.dto.HostResponseSearchDTO;
import com.ebraggair6666.dto.HostResponsePageDTO;
import com.ebraggair6666.dto.HostResponseConvertCriteriaDTO;
import com.ebraggair6666.service.GenericService;
import com.ebraggair6666.dto.common.RequestDTO;
import com.ebraggair6666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostResponseService extends GenericService<HostResponse, Integer> {

	List<HostResponse> findAll();

	ResultDTO addHostResponse(HostResponseDTO hostResponseDTO, RequestDTO requestDTO);

	ResultDTO updateHostResponse(HostResponseDTO hostResponseDTO, RequestDTO requestDTO);

    Page<HostResponse> getAllHostResponses(Pageable pageable);

    Page<HostResponse> getAllHostResponses(Specification<HostResponse> spec, Pageable pageable);

	ResponseEntity<HostResponsePageDTO> getHostResponses(HostResponseSearchDTO hostResponseSearchDTO);
	
	List<HostResponseDTO> convertHostResponsesToHostResponseDTOs(List<HostResponse> hostResponses, HostResponseConvertCriteriaDTO convertCriteria);

	HostResponseDTO getHostResponseDTOById(Integer hostResponseId);



	
}
