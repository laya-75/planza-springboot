package com.planza.events.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="rolemaster")
public class RoleMasterEntity {
	@Column
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int roleid;
	@Column(length = 50, nullable=false)
private String rolename;
	@Column(length=500,nullable =false)
private String roledescription;
	@Column(length=1,columnDefinition ="char(1) default 'Y'")
private char flag;
	@Column(insertable=false,updatable=false,columnDefinition = "TIMESTAMP default CURRENT_TIMESTAMP")
private LocalDateTime createdate;
	@Column(insertable=false,columnDefinition = "TIMESTAMP default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP")
private LocalDateTime modifydate;
	
	
//	public RoleMasterEntity(int roleid, String rolename, String roledescription, char flag, LocalDateTime createdate,
//			LocalDateTime modifydate) {
//		super();
//		this.roleid = roleid;
//		this.rolename = rolename;
//		this.roledescription = roledescription;
//		this.flag = flag;
//		this.createdate = createdate;
//		this.modifydate = modifydate;
	
	public RoleMasterEntity(String rolename, String roledescription) {
		super();
		this.rolename = rolename;
		this.roledescription = roledescription;
	}
	public int getRoleid() {
		return roleid;
	}
	public void setRoleid(int roleid) {
		this.roleid = roleid;
	}
	public String getRolename() {
		return rolename;
	}
	public void setRolename(String rolename) {
		this.rolename = rolename;
	}
	public String getRoledescription() {
		return roledescription;
	}
	public void setRoledescription(String roledescription) {
		this.roledescription = roledescription;
	}
	public char getFlag() {
		return flag;
	}
	public void setFlag(char flag) {
		this.flag = flag;
	}
	public LocalDateTime getCreatedate() {
		return createdate;
	}
	public void setCreatedate(LocalDateTime createdate) {
		this.createdate = createdate;
	}
	public LocalDateTime getModifydate() {
		return modifydate;
	}
	public void setModifydate(LocalDateTime modifydate) {
		this.modifydate = modifydate;
	}
	@PrePersist //for default values execute before the insert statement
	protected void oncreate() {
		this.flag='Y';
	}
	public RoleMasterEntity() {
		super();
	}
	
}
