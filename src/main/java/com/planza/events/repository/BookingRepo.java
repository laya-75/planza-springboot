package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.planza.events.DTO.BirthdayDTO;
import com.planza.events.DTO.BookingDTO;

@Repository
public interface BookingRepo extends JpaRepository<BookingDTO, Long>{
	@Query(value="SELECT * FROM bookings", nativeQuery = true)
	public List<BookingDTO> viewAllBookings();
}
