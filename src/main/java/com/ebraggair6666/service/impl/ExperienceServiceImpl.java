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
import com.ebraggair6666.dao.ExperienceDAO;
import com.ebraggair6666.domain.Experience;
import com.ebraggair6666.dto.ExperienceDTO;
import com.ebraggair6666.dto.ExperienceSearchDTO;
import com.ebraggair6666.dto.ExperiencePageDTO;
import com.ebraggair6666.dto.ExperienceConvertCriteriaDTO;
import com.ebraggair6666.dto.common.RequestDTO;
import com.ebraggair6666.dto.common.ResultDTO;
import com.ebraggair6666.service.ExperienceService;
import com.ebraggair6666.util.ControllerUtils;


@Service
public class ExperienceServiceImpl extends GenericServiceImpl<Experience, Integer> implements ExperienceService {

    private final static Logger logger = LoggerFactory.getLogger(ExperienceServiceImpl.class);

	@Autowired
	ExperienceDAO experienceDao;

	

	@Override
	public GenericDAO<Experience, Integer> getDAO() {
		return (GenericDAO<Experience, Integer>) experienceDao;
	}
	
	public List<Experience> findAll () {
		List<Experience> experiences = experienceDao.findAll();
		
		return experiences;	
		
	}

	public ResultDTO addExperience(ExperienceDTO experienceDTO, RequestDTO requestDTO) {

		Experience experience = new Experience();

		experience.setExperienceId(experienceDTO.getExperienceId());

		experience.setName(experienceDTO.getName());

		experience.setDescription(experienceDTO.getDescription());

		experience.setLocation(experienceDTO.getLocation());

		experience.setPricePerPerson(experienceDTO.getPricePerPerson());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		experience = experienceDao.save(experience);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Experience> getAllExperiences(Pageable pageable) {
		return experienceDao.findAll(pageable);
	}

	public Page<Experience> getAllExperiences(Specification<Experience> spec, Pageable pageable) {
		return experienceDao.findAll(spec, pageable);
	}

	public ResponseEntity<ExperiencePageDTO> getExperiences(ExperienceSearchDTO experienceSearchDTO) {
	
			Integer experienceId = experienceSearchDTO.getExperienceId(); 
 			String name = experienceSearchDTO.getName(); 
 			String description = experienceSearchDTO.getDescription(); 
 			String location = experienceSearchDTO.getLocation(); 
  			String sortBy = experienceSearchDTO.getSortBy();
			String sortOrder = experienceSearchDTO.getSortOrder();
			String searchQuery = experienceSearchDTO.getSearchQuery();
			Integer page = experienceSearchDTO.getPage();
			Integer size = experienceSearchDTO.getSize();

	        Specification<Experience> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, experienceId, "experienceId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			spec = ControllerUtils.andIfNecessary(spec, location, "location"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("location")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Experience> experiences = this.getAllExperiences(spec, pageable);
		
		//System.out.println(String.valueOf(experiences.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(experiences.getTotalPages()));
		
		List<Experience> experiencesList = experiences.getContent();
		
		ExperienceConvertCriteriaDTO convertCriteria = new ExperienceConvertCriteriaDTO();
		List<ExperienceDTO> experienceDTOs = this.convertExperiencesToExperienceDTOs(experiencesList,convertCriteria);
		
		ExperiencePageDTO experiencePageDTO = new ExperiencePageDTO();
		experiencePageDTO.setExperiences(experienceDTOs);
		experiencePageDTO.setTotalElements(experiences.getTotalElements());
		return ResponseEntity.ok(experiencePageDTO);
	}

	public List<ExperienceDTO> convertExperiencesToExperienceDTOs(List<Experience> experiences, ExperienceConvertCriteriaDTO convertCriteria) {
		
		List<ExperienceDTO> experienceDTOs = new ArrayList<ExperienceDTO>();
		
		for (Experience experience : experiences) {
			experienceDTOs.add(convertExperienceToExperienceDTO(experience,convertCriteria));
		}
		
		return experienceDTOs;

	}
	
	public ExperienceDTO convertExperienceToExperienceDTO(Experience experience, ExperienceConvertCriteriaDTO convertCriteria) {
		
		ExperienceDTO experienceDTO = new ExperienceDTO();

		experienceDTO.setExperienceId(experience.getExperienceId());

		experienceDTO.setName(experience.getName());

		experienceDTO.setDescription(experience.getDescription());

		experienceDTO.setLocation(experience.getLocation());

		experienceDTO.setPricePerPerson(experience.getPricePerPerson());
		
		return experienceDTO;
	}

	public ResultDTO updateExperience(ExperienceDTO experienceDTO, RequestDTO requestDTO) {
		
		Experience experience = experienceDao.getById(experienceDTO.getExperienceId());
		
		experience.setExperienceId(ControllerUtils.setValue(experience.getExperienceId(), experienceDTO.getExperienceId()));
		
		experience.setName(ControllerUtils.setValue(experience.getName(), experienceDTO.getName()));
		
		experience.setDescription(ControllerUtils.setValue(experience.getDescription(), experienceDTO.getDescription()));
		
		experience.setLocation(ControllerUtils.setValue(experience.getLocation(), experienceDTO.getLocation()));
		
		experience.setPricePerPerson(ControllerUtils.setValue(experience.getPricePerPerson(), experienceDTO.getPricePerPerson()));

        experience = experienceDao.save(experience);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ExperienceDTO getExperienceDTOById(Integer experienceId) {
	
		Experience experience = experienceDao.getById(experienceId);
		
		ExperienceConvertCriteriaDTO convertCriteria = new ExperienceConvertCriteriaDTO();
		return(this.convertExperienceToExperienceDTO(experience,convertCriteria));
	}

}
