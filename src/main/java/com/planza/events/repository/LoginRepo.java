package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;


import com.planza.events.DTO.LoginDTO;

@Repository
public interface LoginRepo extends JpaRepository<LoginDTO, Integer>{
	
//	@Query(value="call login_verify()", nativeQuery = true)
//
//	public List<LoginDTO> viewUser();
	
	//@Query(value="call login_verify()", nativeQuery = true)
	@Procedure(procedureName="login_verify")
	public String verify_user_login(String useremail,String userpassword);
	
}

