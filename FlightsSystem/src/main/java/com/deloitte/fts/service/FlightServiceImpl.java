package com.deloitte.fts.service;

import com.deloitte.fts.dao.BookingDao;
import com.deloitte.fts.dao.FlightDao;
import com.deloitte.fts.model.Flight;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightDao flightDao;

    @Autowired
    private BookingDao bookingDao;

    @Override
    public List<Flight> searchFlights(String source, String destination) {
        return flightDao.searchFlights(source, destination);
    }

    @Override
    public List<Flight> getAllFlights() {
        return flightDao.findAll();
    }

    @Override
    public Optional<Flight> getFlightById(long flightId) {
        return flightDao.findById(flightId);
    }

    @Override
    public int getAvailableSeats(long flightId) {
        Flight flight = flightDao.findById(flightId)
                .orElseThrow(() -> new NoSuchElementException("Flight not found with id: " + flightId));
        int booked = bookingDao.countBookedSeats(flightId);
        return flight.getCapacity() - booked;
    }
}
