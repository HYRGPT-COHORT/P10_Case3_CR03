package com.deloitte.fts.model;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 * Mirrors the {@code flight} table.
 * flight_id | flight_number | source | destination |
 * departure_time | arrival_time | capacity | price_per_seat
 */
public class Flight {
	private long flightId;
	@NotBlank(message = "Flight number is required")
    private String flightNumber;
	@NotBlank(message = "Source city is required")
    private String source;
	@NotBlank(message = "Destination city is required")
    private String destination;
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime departureTime;
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime arrivalTime;
	@NotBlank(message = "Departure time is required")
    private String departureTimeInput;
	@NotBlank(message = "Arrival time is required")
    private String arrivalTimeInput;
	@Min(value = 1, message = "Capacity must be at least 1")
    private int capacity;
	@NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be positive")
    private BigDecimal pricePerSeat;
	// ---- Constructors ----
    public Flight() {}
    // ---- Getters & Setters ----
    public long getFlightId(){ 
    	return flightId; 
    	}
    public void setFlightId(long flightId){ 
    	this.flightId = flightId; 
    	}
    public String getFlightNumber(){ 
    	return flightNumber; 
    	}
    public void setFlightNumber(String fn){ 
    	this.flightNumber = fn; 
    	}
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
    public LocalDateTime getDepartureTime(){ 
    	return departureTime; 
    	}
    public void setDepartureTime(LocalDateTime dt){ 
    	this.departureTime = dt; 
    	}
    public LocalDateTime getArrivalTime(){ 
    	return arrivalTime; 
    	}
    public void setArrivalTime(LocalDateTime at){ 
    	this.arrivalTime = at; 
    	}
    public String getDepartureTimeInput(){ 
    	return departureTimeInput; 
    	}
    public void setDepartureTimeInput(String input){ 
    	this.departureTimeInput = input; 
    	}
    public String getArrivalTimeInput(){ 
    	return arrivalTimeInput; 
    	}
    public void setArrivalTimeInput(String input){ 
    	this.arrivalTimeInput = input; 
    	}
    public int getCapacity(){ 
    	return capacity; 
    	}
    public void setCapacity(int capacity){ 
    	this.capacity = capacity; 
    	}
    public BigDecimal getPricePerSeat(){ 
    	return pricePerSeat; 
    	}
    public void setPricePerSeat(BigDecimal price){ 
    	this.pricePerSeat = price; 
    	}

    /** Formatted departure for display in JSP */
    public String getDepartureFormatted() {
        if (departureTime == null) return "";
        return departureTime.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm"));
    }

    /** Formatted arrival for display in JSP */
    public String getArrivalFormatted() {
        if (arrivalTime == null) return "";
        return arrivalTime.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm"));
    }

    public String getDepartureTime24() {
        if (departureTime == null) return "";
        return departureTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    public String getArrivalTime24() {
        if (arrivalTime == null) return "";
        return arrivalTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    @Override
    public String toString() {
        return "Flight{id=" + flightId + ", number='" + flightNumber
                + "', " + source + "→" + destination + "}";
    }
}
