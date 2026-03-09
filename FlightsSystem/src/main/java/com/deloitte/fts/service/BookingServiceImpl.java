package com.deloitte.fts.service;

import com.deloitte.fts.config.AppConstants;
import com.deloitte.fts.dao.BookingDao;
import com.deloitte.fts.dao.FlightDao;
import com.deloitte.fts.dao.TicketDao;
import com.deloitte.fts.model.Booking;
import com.deloitte.fts.model.Flight;
import com.deloitte.fts.model.Ticket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired private BookingDao bookingDao;
    @Autowired private FlightDao  flightDao;
    @Autowired private TicketDao  ticketDao;

    @Override
    @Transactional
    public long createBooking(Booking booking, List<Ticket> tickets) {
        // 1. Validate flight exists and has enough available seats
        Flight flight = flightDao.findById(booking.getFlightId())
            .orElseThrow(() -> new NoSuchElementException("Flight not found with id: " + booking.getFlightId()));

        int bookedSeats     = bookingDao.countBookedSeats(booking.getFlightId());
        int availableSeats  = flight.getCapacity() - bookedSeats;

        if (booking.getSeats() <= 0) {
            throw new IllegalArgumentException("Number of seats must be at least 1.");
        }
        if (booking.getSeats() > availableSeats) {
            throw new IllegalArgumentException("Only " + availableSeats + " seat(s) available on this flight.");
        }

        // 2. Calculate total price and stamp booking date
        BigDecimal totalPrice = flight.getPricePerSeat()
                .multiply(BigDecimal.valueOf(booking.getSeats()));
        booking.setTotalPrice(totalPrice);
        booking.setBookingDate(LocalDate.now());
        booking.setStatus(AppConstants.STATUS_BOOKED);

        // 3. Persist the booking
        long bookingId = bookingDao.save(booking);

        // 4. Persist one ticket per passenger
        for (int i = 0; i < tickets.size(); i++) {
            Ticket t = tickets.get(i);
            t.setBookingId(bookingId);
            t.setJourneyDate(booking.getJourneyDate());
            t.setStatus(AppConstants.STATUS_BOOKED);
            t.setSeatNo(flight.getFlightNumber() + "-" + (bookedSeats + i + 1));
            ticketDao.save(t);
        }

        return bookingId;
    }

    @Override
    @Transactional
    public void cancelBooking(long bookingId, long userId) {
        Booking booking = bookingDao.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Booking not found with id: " + bookingId));

        // Security: ensure the booking belongs to the requesting user
        if (booking.getUserId() != userId) {
            throw new IllegalArgumentException("You are not authorised to cancel this booking.");
        }

        if (AppConstants.STATUS_CANCELLED.equals(booking.getStatus())) {
            throw new IllegalArgumentException("Booking is already cancelled.");
        }

        bookingDao.updateStatus(bookingId, AppConstants.STATUS_CANCELLED);
        ticketDao.cancelByBookingId(bookingId);
    }

    @Override
    public List<Booking> getBookingsByUserId(long userId) {
        return bookingDao.findByUserId(userId);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingDao.findAll();
    }

    @Override
    public Booking getBookingById(long bookingId) {
        return bookingDao.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Booking not found with id: " + bookingId));
    }

    @Override
    public List<Ticket> getTicketsByBookingId(long bookingId) {
        return ticketDao.findByBookingId(bookingId);
    }

    @Override
    public List<Ticket> getTicketsByUserId(long userId) {
        return ticketDao.findByUserId(userId);
    }
}
