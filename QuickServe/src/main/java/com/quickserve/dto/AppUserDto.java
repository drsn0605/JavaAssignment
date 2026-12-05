package com.quickserve.dto;

import com.quickserve.entity.Role;

public class AppUserDto {

	//AppUserDto describes what the API returns. 
	//It includes account details but no password, 
	//so the password or its hash can’t accidentally be sent back to the client.
	
    private Long id;
    private String username;
    private Role role;
    private boolean active;

    public AppUserDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}