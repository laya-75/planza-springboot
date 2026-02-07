package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.planza.events.DTO.ProductsDTO;


@Repository
public interface ProductsRepo extends JpaRepository<ProductsDTO, Integer> {

	@Query(value="call getproductevents()", nativeQuery = true)

	public List<ProductsDTO> viewAllCategory();
}
