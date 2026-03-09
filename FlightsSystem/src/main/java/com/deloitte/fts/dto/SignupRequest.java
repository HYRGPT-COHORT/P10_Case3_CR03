package com.deloitte.fts.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
/**
 * Form-backing bean for the registration page.
 * Validates user-supplied registration data before passing to the service layer.
 */
public class SignupRequest {
	@NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;
	@NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
	@NotBlank(message = "Please confirm your password")
    private String confirmPassword;
	@NotBlank(message = "Role is required")
    @Pattern(regexp = "ADMIN|USER", message = "Role must be ADMIN or USER")
    private String role;
	// ---- Getters & Setters ----
    public String getEmail() { 
    	return email; 
    	}
    public void setEmail(String email)  { 
    	this.email = email; 
    	}
    public String getPassword()  { 
    	return password; 
    	}
    public void setPassword(String password){ 
    	this.password = password; 
    	}

    public String getConfirmPassword(){ 
    	return confirmPassword; 
    	}
    public void setConfirmPassword(String cp){ 
    	this.confirmPassword = cp; 
    	}
    public String getRole(){ 
    	return role; 
    	}
    public void setRole(String role){ 
    	this.role = role; 
    	}
    /** Convenience check used in service layer */
    public boolean passwordsMatch() {
        return password != null && password.equals(confirmPassword);
    }
}
