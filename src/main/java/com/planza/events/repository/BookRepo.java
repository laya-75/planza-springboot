package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.planza.events.DTO.BooksDTO;
@Repository

public interface BookRepo extends JpaRepository<BooksDTO,Integer> 

{

	@Query(value="call getAllBooks()", nativeQuery = true)

	public List<BooksDTO> viewAllBooks();

}


