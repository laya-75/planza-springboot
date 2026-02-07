package com.planza.events.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.planza.events.entity.RoleMasterEntity;

@Repository
//T is for class or entity
//and ID will ask for data or primary key it should be a class(not datatype)
public interface RoleMasterrepository extends JpaRepository<RoleMasterEntity, Integer>{
	//save method from jpa repository is called
	//save method will do below things:
	//1.will convert java obj into insert statement.
	//2.will execute the statement at DB level with transaction

}
