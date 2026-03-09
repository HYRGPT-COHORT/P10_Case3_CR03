package com.deloitte.fts.service;

import java.util.List;

import com.deloitte.fts.model.Booking;
import com.deloitte.fts.model.Ticket;

/** Business operations for the booking lifecycle. */
public interface BookingService {

    /**
     * Create a booking for a user on a flight, along with the passenger tickets.
     *
     * @param booking  populated booking object (userId, flightId, seats, journeyDate set)
     * @param tickets  one {@link Ticket} per passenger (passengerName, gender, age set)
     * @return         the generated booking_id
     */
    long createBooking(Booking booking, List<Ticket> tickets);

    /**
     * Cancel a booking (and its tickets).
     * Throws {@code BusinessException} if the booking is already cancelled.
     */
    void cancelBooking(long bookingId, long userId);

    List<Booking> getBookingsByUserId(long userId);

    List<Booking> getAllBookings();

    Booking getBookingById(long bookingId);

    List<Ticket> getTicketsByBookingId(long bookingId);

    List<Ticket> getTicketsByUserId(long userId);
}
