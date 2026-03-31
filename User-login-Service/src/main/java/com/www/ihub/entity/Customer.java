package com.www.ihub.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "loginpage")
public class Customer {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cId;
	
	private String cName;
	
	private String cEmail;
	
	private String cPwd;
	
	private String cRole;

	public Customer() {}
	
	public Long getcId() {
		return cId;
	}

	public void setcId(Long cId) {
		this.cId = cId;
	}
	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public String getcEmail() {
		return cEmail;
	}

	public void setcEmail(String cEmail) {
		this.cEmail = cEmail;
	}

	public String getcPwd() {
		return cPwd;
	}

	public void setcPwd(String cPwd) {
		this.cPwd = cPwd;
	}

	public String getcRole() {
		return cRole;
	}

	public void setcRole(String cRole) {
		this.cRole = cRole;
	}

}
