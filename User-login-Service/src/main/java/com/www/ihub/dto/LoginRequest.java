package com.www.ihub.dto;

public class LoginRequest
{
	private String cName;
	
	private String cPwd;
	

	public LoginRequest()
	{}

	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}
	public String getcPwd() {
		return cPwd;
	}
	public void setcPwd(String cPwd) {
		this.cPwd = cPwd;
	}
}
