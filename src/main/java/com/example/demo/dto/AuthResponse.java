package com.example.demo.dto;

public class AuthResponse {

	 private String Token;
	 private String message;
	 public AuthResponse() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 public AuthResponse(String token, String message) {
		super();
		Token = token;
		this.message = message;
	 }
	 public String getToken() {
		 return Token;
	 }
	 public void setToken(String token) {
		 Token = token;
	 }
	 public String getMessage() {
		 return message;
	 }
	 public void setMessage(String message) {
		 this.message = message;
	 }
	 
	 
	 
}
