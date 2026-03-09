package com.deloitte.fts.model;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
/**
 * Mirrors the {@code users} table.
 * user_id | email | password | role
 */
public class User {
	private long userId;
	@NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;
	@NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
	private String role;
	// ---- Constructors ----
    public User() {}
    public User(long userId, String email, String password, String role) {
        this.userId   = userId;
        this.email    = email;
        this.password = password;
        this.role     = role;
    }
    // ---- Getters & Setters ----
    public long getUserId(){ 
    	return userId; 
    	}
    public void setUserId(long userId){ 
    	this.userId = userId; 
    	}
    public String getEmail(){ 
    	return email; 
    	}
    public void setEmail(String email){ 
    	this.email = email; 
    	}
    public String getPassword(){ 
    	return password; 
    	}
    public void setPassword(String password){ 
    	this.password = password; 
    	}
    public String getRole(){ 
    	return role; 
    	}
    public void setRole(String role){ 
    	this.role = role; 
    	}
    @Override
    public String toString() {
        return "User{userId=" + userId + ", email='" + email + "', role='" + role + "'}";
    }
}
