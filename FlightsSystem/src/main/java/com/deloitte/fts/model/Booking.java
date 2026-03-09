package com.deloitte.fts.model;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 * Mirrors the {@code booking} table.
 * booking_id | booking_date | journey_date | seats | total_price | status | flight_id | user_id
 */
public class Booking {
	private long bookingId;
    private LocalDate bookingDate;
    private LocalDate journeyDate;
    private int seats;
    private BigDecimal totalPrice;
    private String status;
    private long flightId;
    private long userId;
    // Convenience fields populated via JOIN queries (not stored in DB)
    private String flightNumber;
    private String source;
    private String destination;
    private String userEmail;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    // ---- Constructors ----
    public Booking() {}
    // ---- Getters & Setters ----
    public long getBookingId(){ 
    	return bookingId; 
    	}
    public void setBookingId(long bookingId){ 
    	this.bookingId = bookingId; 
    	}
    public LocalDate getBookingDate(){ 
    	return bookingDate; 
    	}
    public void setBookingDate(LocalDate bd){ 
    	this.bookingDate = bd; 
    	}
    public LocalDate getJourneyDate(){ 
    	return journeyDate; 
    	}
    public void setJourneyDate(LocalDate jd){ 
    	this.journeyDate = jd; 
    	}
    public int getSeats(){ 
    	return seats; 
    	}
    public void setSeats(int seats){ 
    	this.seats = seats; 
    	}
    public BigDecimal getTotalPrice(){ 
    	return totalPrice; 
    	}
    public void setTotalPrice(BigDecimal tp){ 
    	this.totalPrice = tp; 
    	}
    public String getStatus(){ 
    	return status; 
    	}
    public void setStatus(String status){ 
    	this.status = status; 
    	}
    public long getFlightId(){ 
    	return flightId; 
    	}
    public void setFlightId(long flightId){ 
    	this.flightId = flightId; 
    	}
    public long getUserId(){ 
    	return userId; 
    	}
    public void setUserId(long userId){ 
    	this.userId = userId; 
    	}

    // Convenience (JOIN) fields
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

    public String getUserEmail(){ 
    	return userEmail; 
    	}
    public void setUserEmail(String email){ 
    	this.userEmail = email; 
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

    public String getDepartureTime24() {
        if (departureTime == null) return "";
        return departureTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    public String getArrivalTime24() {
        if (arrivalTime == null) return "";
        return arrivalTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }
}
