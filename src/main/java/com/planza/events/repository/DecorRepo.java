package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.planza.events.DTO.DecorDTO;

@Repository
public interface DecorRepo extends JpaRepository<DecorDTO, Integer>{

	@Query(value="call geteventdecor()", nativeQuery = true)

	public List<DecorDTO> viewAllCategory();
	
	
}
