package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.planza.events.DTO.BirthdayDTO;



@Repository
public interface BirthdayRepo extends JpaRepository<BirthdayDTO, Integer>{

	@Query(value="call getbirthday()", nativeQuery = true)

	public List<BirthdayDTO> viewAllCategory();
	
}

