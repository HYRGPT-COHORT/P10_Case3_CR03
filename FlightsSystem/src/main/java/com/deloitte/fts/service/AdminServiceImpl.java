package com.deloitte.fts.service;

import com.deloitte.fts.dao.BookingDao;
import com.deloitte.fts.dao.FlightDao;
import com.deloitte.fts.model.Booking;
import com.deloitte.fts.model.Flight;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired private FlightDao  flightDao;
    @Autowired private BookingDao bookingDao;

    @Override
    @Transactional
    public long addFlight(Flight flight) {
        try {
            return flightDao.save(flight);
        } catch (DataIntegrityViolationException ex) {
            throw new IllegalArgumentException("Flight number already exists. Please use a different flight number.", ex);
        }
    }

    @Override
    @Transactional
    public void updateFlight(Flight flight) {
        flightDao.findById(flight.getFlightId())
                .orElseThrow(() -> new NoSuchElementException("Flight not found with id: " + flight.getFlightId()));
        flightDao.update(flight);
    }

    @Override
    @Transactional
    public void deleteFlight(long flightId) {
        flightDao.findById(flightId)
                .orElseThrow(() -> new NoSuchElementException("Flight not found with id: " + flightId));
        try {
            flightDao.deleteById(flightId);
        } catch (DataIntegrityViolationException ex) {
            throw new IllegalArgumentException("Cannot delete this flight because bookings already exist for it.", ex);
        }
    }

    @Override
    public List<Flight> getAllFlights() {
        return flightDao.findAll();
    }

    @Override
    public Flight getFlightById(long flightId) {
        return flightDao.findById(flightId)
                .orElseThrow(() -> new NoSuchElementException("Flight not found with id: " + flightId));
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingDao.findAll();
    }
}
