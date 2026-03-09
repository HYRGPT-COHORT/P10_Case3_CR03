package com.deloitte.fts.service;

import java.util.List;

import com.deloitte.fts.model.Booking;
import com.deloitte.fts.model.Flight;

/** Admin-specific operations: manage flights and view all bookings. */
public interface AdminService {

    long addFlight(Flight flight);

    void updateFlight(Flight flight);

    void deleteFlight(long flightId);

    List<Flight>  getAllFlights();

    Flight getFlightById(long flightId);

    List<Booking> getAllBookings();
}
