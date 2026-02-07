package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.planza.events.DTO.WeddingDTO;

@Repository
public interface WeddingRepo extends JpaRepository<WeddingDTO, Long> {
	
	@Query(value="call getwedcategory()", nativeQuery = true)
	public List<WeddingDTO> viewAllCategory();
	
	@Query(value="SELECT * FROM weddings WHERE weddingid = ?1", nativeQuery = true)
	public WeddingDTO findWeddingById(Long id);
	
}
