package com.deloitte.fts.dao;

import java.util.List;

import com.deloitte.fts.model.Ticket;

/** Data access operations for the {@code ticket} table. */
public interface TicketDao {

    /** Insert a single ticket and return the generated pnr_no. */
    long save(Ticket ticket);

    /** Retrieve all tickets for a given booking. */
    List<Ticket> findByBookingId(long bookingId);

    /** Retrieve all tickets for a given user via JOIN. */
    List<Ticket> findByUserId(long userId);

    /** Update the status of all tickets belonging to a booking. */
    void cancelByBookingId(long bookingId);
}
