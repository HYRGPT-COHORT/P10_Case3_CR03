package com.deloitte.fts.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.fts.model.Flight;

/** Business operations related to flight data. */
public interface FlightService {

    List<Flight> searchFlights(String source, String destination);

    List<Flight> getAllFlights();

    Optional<Flight> getFlightById(long flightId);

    /** Returns available seats for the given flight (capacity - booked seats). */
    int getAvailableSeats(long flightId);
}
