package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.planza.events.entity.RoleMasterEntity;
import com.planza.events.service.RoleMasterservice;

@RestController
public class RoleMasterController {
	@Autowired
RoleMasterservice rms;
	@PostMapping("/addurole")
	
	public String rolemaster_add(@RequestBody RoleMasterEntity UserRM) {
		rms.addRecord(UserRM); // adds service layer and will execute the method
		return "Record Added Successfully!!!";
	}
	//gives all roles
	@GetMapping("/getroles")
		public List<RoleMasterEntity> get_all_roles(){
		return rms.getAllRoles();
	}
	//gives specific role through pathvariable
	@GetMapping("/getrole/{id}")
		public RoleMasterEntity get_role(@PathVariable ("id")int role_id) {
			return rms.getrole(role_id);
		}
	@DeleteMapping("/deleterole")
	public String d_roles (){
		rms.deleterole();
		return "All Records Deleted";
	}
	
	@DeleteMapping("/deleterole/{id}")
		public String delete_id(@PathVariable("id")int id) {
			return rms.deleterolebyid(id);
		}
	@PutMapping("/updaterole/{id}")
	public String u_role (@PathVariable("id")int id,@RequestBody RoleMasterEntity rem) {
		return rms.modifyrole(id,rem);
	}
	
}


