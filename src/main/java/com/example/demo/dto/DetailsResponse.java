package com.example.demo.dto;

public class DetailsResponse {

	private Long id;
	
	private String name;
	private String email;
	private String countryCode;
	private String phone;
	private String address;
	private String pdfFilePath;
	private String videoFilePath;
	public DetailsResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DetailsResponse(Long id, String name, String email, String countryCode, String phone, String address,
			String pdfFilePath, String videoFilePath) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.countryCode = countryCode;
		this.phone = phone;
		this.address = address;
		this.pdfFilePath = pdfFilePath;
		this.videoFilePath = videoFilePath;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public String getPdfFilePath() {
		return pdfFilePath;
	}
	public void setPdfFilePath(String pdfFilePath) {
		this.pdfFilePath = pdfFilePath;
	}
	public String getVideoFilePath() {
		return videoFilePath;
	}
	public void setVideoFilePath(String videoFilePath) {
		this.videoFilePath = videoFilePath;
	}
	
	
	
}
