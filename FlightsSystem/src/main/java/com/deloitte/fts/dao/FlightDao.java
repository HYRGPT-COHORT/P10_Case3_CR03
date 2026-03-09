package com.deloitte.fts.dao;

import java.util.List;
import java.util.Optional;

import com.deloitte.fts.model.Flight;

/** Data access operations for the {@code flight} table. */
public interface FlightDao {

    /** Search flights by source and destination. */
    List<Flight> searchFlights(String source, String destination);

    /** Return all flights (admin view). */
    List<Flight> findAll();

    /** Find a single flight by its primary key. */
    Optional<Flight> findById(long flightId);

    /** Insert a new flight and return the generated flight_id. */
    long save(Flight flight);

    /** Update an existing flight record. */
    void update(Flight flight);

    /** Delete a flight by primary key. */
    void deleteById(long flightId);
}
