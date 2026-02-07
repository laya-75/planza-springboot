package com.planza.events.DTO;

public class UserDetails {
private int userid;
private String username;
private String useremail;
private String emailstatus;
private String rolename;
private String accountstatus;
private String lastlogindate;

public int getUserid() {
	return userid;
}
public void setUserid(int userid) {
	this.userid = userid;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getUseremail() {
	return useremail;
}
public void setUseremail(String useremail) {
	this.useremail = useremail;
}
public String getEmailstatus() {
	return emailstatus;
}
public void setEmailstatus(String emailstatus) {
	this.emailstatus = emailstatus;
}
public String getRolename() {
	return rolename;
}
public void setRolename(String rolename) {
	this.rolename = rolename;
}
public String getAccountstatus() {
	return accountstatus;
}
public void setAccountstatus(String accountstatus) {
	this.accountstatus = accountstatus;
}
public String getLastlogindate() {
	return lastlogindate;
}
public void setLastlogindate(String lastlogindate) {
	this.lastlogindate = lastlogindate;
}
public UserDetails(int userid, String username, String useremail, String emailstatus, String rolename,
		String accountstatus, String lastlogindate) {
	super();
	this.userid = userid;
	this.username = username;
	this.useremail = useremail;
	this.emailstatus = emailstatus;
	this.rolename = rolename;
	this.accountstatus = accountstatus;
	this.lastlogindate = lastlogindate;
}




}
