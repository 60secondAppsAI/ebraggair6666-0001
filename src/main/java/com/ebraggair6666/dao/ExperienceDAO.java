package com.ebraggair6666.dao;

import java.util.List;
import java.util.Date;

import com.ebraggair6666.dao.GenericDAO;
import com.ebraggair6666.domain.Experience;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ExperienceDAO extends GenericDAO<Experience, Integer> {
  
	List<Experience> findAll();
	


}

