package com.deloitte.fts.model;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
/**
 * Mirrors the {@code ticket} table.
 * pnr_no | passenger_name | gender | age | journey_date | seat_no | status | booking_id
 */
public class Ticket {
	private long pnrNo;
	@NotBlank(message = "Passenger name is required")
    @Size(min = 2, max = 50, message = "Name must be 2–50 characters")
    private String passengerName;
	private String gender;
	@Min(value = 1, message = "Age must be at least 1")
    @Max(value = 120, message = "Enter a valid age")
    private int age;
	private LocalDate journeyDate;
    private String seatNo;
    private String status;
    private long bookingId;
    // ---- Constructors ----
    public Ticket() {}
    // ---- Getters & Setters ----
    public long getPnrNo(){ 
    	return pnrNo; 
    	}
    public void setPnrNo(long pnrNo){ 
    	this.pnrNo = pnrNo; 
    	}
    public String getPassengerName(){ 
    	return passengerName; 
    	}
    public void setPassengerName(String name){ 
    	this.passengerName = name; 
    	}
    public String getGender(){ 
    	return gender; 
    	}
    public void setGender(String gender){ 
    	this.gender = gender; 
    	}
    public int getAge(){ 
    	return age; 
    	}
    public void setAge(int age){ 
    	this.age = age; 
    	}

    public LocalDate getJourneyDate(){ 
    	return journeyDate; 
    	}
    public void setJourneyDate(LocalDate jd){ 
    	this.journeyDate = jd; 
    	}

    public String getSeatNo(){ 
    	return seatNo; 
    	}
    public void setSeatNo(String seatNo){ 
    	this.seatNo = seatNo; 
    	}
    public String getStatus(){ 
    	return status; 
    	}
    public void setStatus(String status){ 
    	this.status = status; 
    	}
    public long getBookingId(){ 
    	return bookingId; 
    	}
    public void setBookingId(long bookingId){ 
    	this.bookingId = bookingId; 
    	}
}
