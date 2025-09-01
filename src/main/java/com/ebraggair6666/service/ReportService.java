package com.ebraggair6666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggair6666.domain.Report;
import com.ebraggair6666.dto.ReportDTO;
import com.ebraggair6666.dto.ReportSearchDTO;
import com.ebraggair6666.dto.ReportPageDTO;
import com.ebraggair6666.dto.ReportConvertCriteriaDTO;
import com.ebraggair6666.service.GenericService;
import com.ebraggair6666.dto.common.RequestDTO;
import com.ebraggair6666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReportService extends GenericService<Report, Integer> {

	List<Report> findAll();

	ResultDTO addReport(ReportDTO reportDTO, RequestDTO requestDTO);

	ResultDTO updateReport(ReportDTO reportDTO, RequestDTO requestDTO);

    Page<Report> getAllReports(Pageable pageable);

    Page<Report> getAllReports(Specification<Report> spec, Pageable pageable);

	ResponseEntity<ReportPageDTO> getReports(ReportSearchDTO reportSearchDTO);
	
	List<ReportDTO> convertReportsToReportDTOs(List<Report> reports, ReportConvertCriteriaDTO convertCriteria);

	ReportDTO getReportDTOById(Integer reportId);



	
}
