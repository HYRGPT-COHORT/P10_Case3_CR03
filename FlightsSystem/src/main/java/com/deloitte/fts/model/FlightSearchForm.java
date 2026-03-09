package com.deloitte.fts.model;
import jakarta.validation.constraints.NotBlank;
/**
 * Form-backing bean for the flight search widget on the home / search pages.
 */
public class FlightSearchForm {
	@NotBlank(message = "Source city is required")
    private String source;
	@NotBlank(message = "Destination city is required")
    private String destination;
	// ---- Getters & Setters ----
    public String getSource(){ 
    	return source; 
    	}
    public void setSource(String source){ 
    	this.source = source; 
    	}
    public String getDestination(){ 
    	return destination; 
    	}
    public void setDestination(String dest){ 
    	this.destination = dest; 
    	}
}
