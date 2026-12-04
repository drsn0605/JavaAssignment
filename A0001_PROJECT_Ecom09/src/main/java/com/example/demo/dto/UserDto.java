package com.example.demo.dto;

import java.util.HashSet;
import java.util.Set;

public class UserDto {
	private Long id;
    private String name;
    private String email;
    private String mobile;
    private String password;
    private String address;
    private boolean enabled = true;
    private Set<RoleDto> roles = new HashSet<>();
//    private List<AddressDto> addresses = new ArrayList<>();
    
//	public List<AddressDto> getAddresses() {
//		return addresses;
//	}
//	public void setAddresses(List<AddressDto> addresses) {
//		this.addresses = addresses;
//	}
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
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public Set<RoleDto> getRoles() {
		return roles;
	}
	public void setRoles(Set<RoleDto> roles) {
		this.roles = roles;
	}
    
    
}
