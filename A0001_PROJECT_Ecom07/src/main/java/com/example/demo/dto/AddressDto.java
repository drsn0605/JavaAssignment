package com.example.demo.dto;

public class AddressDto {
	
	private Long id;
	private UserDto user;
	private String addressLine;
	private String city;
	private String state;
	private String pincode;
	private String country;
	private boolean isDeafult = false;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public UserDto getUser() {
		return user;
	}
	public void setUser(UserDto user) {
		this.user = user;
	}
	public String getAddressLine() {
		return addressLine;
	}
	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public boolean isDeafult() {
		return isDeafult;
	}
	public void setDeafult(boolean isDeafult) {
		this.isDeafult = isDeafult;
	}
	
	
}
