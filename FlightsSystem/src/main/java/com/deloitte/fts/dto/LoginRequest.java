package com.deloitte.fts.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
/**
 * Form-backing bean for the login page.
 */
public class LoginRequest {
	@NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;
	@NotBlank(message = "Password is required")
    private String password;
	@NotBlank(message = "Role is required")
    @Pattern(regexp = "ADMIN|USER", message = "Role must be ADMIN or USER")
    private String role;
	// ---- Getters & Setters ----
    public String getEmail(){ 
    	return email; 
    	}
    public void setEmail(String email){ 
    	this.email = email; 
    	}
    public String getPassword(){ 
    	return password; 
    	}
    public void setPassword(String pwd){ 
    	this.password = pwd; 
    	}
    public String getRole(){ 
    	return role; 
    	}
    public void setRole(String role){ 
    	this.role = role; 
    	}
}
