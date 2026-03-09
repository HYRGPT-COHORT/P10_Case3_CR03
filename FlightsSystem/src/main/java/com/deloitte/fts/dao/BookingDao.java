package com.deloitte.fts.dao;

import java.util.List;
import java.util.Optional;

import com.deloitte.fts.model.Booking;

/** Data access operations for the {@code booking} table. */
public interface BookingDao {

    /** Insert a booking and return the generated booking_id. */
    long save(Booking booking);

    /** Find booking by primary key. */
    Optional<Booking> findById(long bookingId);

    /** All bookings for a specific user, enriched with flight info. */
    List<Booking> findByUserId(long userId);

    /** All bookings in the system (admin). */
    List<Booking> findAll();

    /** Sum of booked seats on a flight (status = 'BOOKED'). Used for availability check. */
    int countBookedSeats(long flightId);

    /** Update status field of a booking. */
    void updateStatus(long bookingId, String status);
}
