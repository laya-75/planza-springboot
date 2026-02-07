package com.planza.events.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.planza.events.entity.RoleMasterEntity;
import com.planza.events.repository.RoleMasterrepository;

@Service
public class RoleMasterservice {
	@Autowired
	RoleMasterrepository RoleRepo;
	
	public void addRecord(RoleMasterEntity RM) {
		
		//RoleMasterEntity RM=new RoleMasterEntity("User", "For UserLogin");
		RoleRepo.save(RM);//will go to the repository and will call the save method
		//RoleRepo.findAll();//gives obj of list<entity> if there are 5fields it will store in 5objs	
	}
	
	//gives all roles
	public List<RoleMasterEntity> getAllRoles(){
		return RoleRepo.findAll(); //gives obj of list<entity> if there are 5fields it will store in 5objs
	}
	
	//gives single obj ie.single role
	public RoleMasterEntity getrole(int rid) {
		return RoleRepo.findById(rid).orElseThrow(() -> new RuntimeException("Role ID not found"+ rid));
	}
	
	public void deleterole() {
		 RoleRepo.deleteAll();	
	}
	
	public String deleterolebyid(int rid) {
		if(RoleRepo.existsById(rid)) {
			RoleRepo.deleteById(rid);
			return "Record for ID"+ rid+"deleted successfully";
		}
		else {
		RoleRepo.deleteById(rid);
		}
		return "Record for ID "+ rid+" not exists";
	}
	
	public String modifyrole(int rid ,RoleMasterEntity rem) { 
		Optional <RoleMasterEntity> optionalrole=RoleRepo.findById(rid) ;
			if(optionalrole.isPresent()) {
				RoleMasterEntity existingRole =optionalrole.get();
				existingRole.setRolename(rem.getRolename());
				existingRole.setRoledescription(rem.getRoledescription());
				if(rem.getFlag()!=' ' && rem.getFlag()!= '\0') {
					existingRole.setFlag(rem.getFlag());
				}
				RoleRepo.save(existingRole);
				return "Record ID "+rid +" changes successfully";
				}
			
			else {
				return "Record ID "+rid +" not found ";
			}
	}
}		
	
