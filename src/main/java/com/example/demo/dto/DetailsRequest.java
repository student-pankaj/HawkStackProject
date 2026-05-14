package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class DetailsRequest {
	@NotBlank(message = " Name is requuired")
	private String name;
	
	@NotBlank(message = "email is required")
	private String email;
	@NotBlank(message = "Country code is required")
	private String countryCode;
	@NotBlank(message = "phone is required")
	private String phone;
	@NotBlank(message = "add is required")
	private String address;
	public DetailsRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	

}
