package com.deloitte.fts.controller;

import com.deloitte.fts.config.AppConstants;
import com.deloitte.fts.model.Booking;
import com.deloitte.fts.model.Flight;
import com.deloitte.fts.model.Ticket;
import com.deloitte.fts.service.BookingService;
import com.deloitte.fts.service.FlightService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles the full booking lifecycle:
 * Step 1 → booking-form.jsp   : select seats + journey date
 * Step 2 → add-passenger.jsp  : enter passenger details per seat
 * Step 3 → booking-confirmation.jsp : confirmation of created booking
 */
@Controller
@RequestMapping("/bookings")
public class BookingController {

    @Autowired private FlightService  flightService;
    @Autowired private BookingService bookingService;

    // ---- Step 1: Show booking form ----------------------------------------
    @GetMapping("/book/{flightId}")
    public String showBookingForm(@PathVariable("flightId") long flightId,
                                  @RequestParam(value = "date", required=false) String date,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        if (session.getAttribute(AppConstants.SESSION_USER_ID) == null) {
            return "redirect:/login";
        }
        Flight flight = flightService.getFlightById(flightId).orElse(null);
        if (flight == null) {
            return "redirect:/home?error=Selected%20flight%20not%20available";
        }
        int available = flightService.getAvailableSeats(flightId);
        if (available <= 0) {
            return "redirect:/home?error=No%20seats%20available%20on%20selected%20flight";
        }

        Booking booking = new Booking();
        booking.setFlightId(flightId);
        if (date != null && !date.trim().isEmpty()) {

            try {

                booking.setJourneyDate(LocalDate.parse(date));

            } catch (Exception e) {

                booking.setJourneyDate(LocalDate.now());

            }

        } else {

            booking.setJourneyDate(LocalDate.now());

        }

        model.addAttribute("flight",    flight);
        model.addAttribute("available", available);
        model.addAttribute("booking",   booking);
        model.addAttribute("minJourneyDate", LocalDate.now().toString());
        model.addAttribute("journeyDateValue",
            booking.getJourneyDate() != null ? booking.getJourneyDate().toString() : "");
        return "booking-form";
    }

    // ---- Step 2: Show passenger details form --------------------------------
    @PostMapping("/passengers")
    public String showPassengerForm(@RequestParam("flightId") long flightId,
                                    @RequestParam("seats") int seats,
                                    @RequestParam("journeyDate") String journeyDate,
                                    HttpSession session,
                                    RedirectAttributes redirectAttributes,
                                    Model model) {
        if (session.getAttribute(AppConstants.SESSION_USER_ID) == null) {
            return "redirect:/login";
        }
        if (seats < 1) {
            redirectAttributes.addFlashAttribute("error", "Please select at least one seat.");
            return "redirect:/bookings/book/" + flightId;
        }
        Flight flight = flightService.getFlightById(flightId).orElse(null);
        if (flight == null) {
            return "redirect:/home?error=Selected%20flight%20not%20available";
        }
        int availableSeats = flightService.getAvailableSeats(flightId);
        if (seats > availableSeats) {
            redirectAttributes.addFlashAttribute("error", "Only " + availableSeats + " seat(s) available on this flight.");
            return "redirect:/bookings/book/" + flightId;
        }

        // Build empty ticket list with <seats> entries
        List<Ticket> passengers = new ArrayList<>();
        for (int i = 0; i < seats; i++) {
            passengers.add(new Ticket());
        }

        BigDecimal estimatedTotal = flight.getPricePerSeat().multiply(BigDecimal.valueOf(seats));

        model.addAttribute("flight",      flight);
        model.addAttribute("seats",       seats);
        model.addAttribute("journeyDate", journeyDate);
        model.addAttribute("passengers",  passengers);
        model.addAttribute("estimatedTotal", estimatedTotal);
        return "add-passenger";
    }

    // ---- Step 3: Confirm and create booking ---------------------------------
    @PostMapping("/confirm")
    public String confirmBooking(@RequestParam("flightId") long flightId,
                                 @RequestParam("seats") int seats,
                                 @RequestParam("journeyDate") String journeyDate,
                                 @RequestParam("passengerNames") List<String> passengerNames,
                                 @RequestParam("genders") List<String> genders,
                                 @RequestParam("ages") List<Integer> ages,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        Long userId = (Long) session.getAttribute(AppConstants.SESSION_USER_ID);
        if (userId == null) return "redirect:/login";
        if (seats < 1) {
            redirectAttributes.addFlashAttribute("error", "Please select at least one seat.");
            return "redirect:/bookings/book/" + flightId;
        }
        if (passengerNames == null || genders == null || ages == null
                || passengerNames.size() < seats || genders.size() < seats || ages.size() < seats) {
            redirectAttributes.addFlashAttribute("error", "Please provide passenger details for all selected seats.");
            return "redirect:/bookings/book/" + flightId;
        }

        // Build Booking
        Booking booking = new Booking();
        booking.setFlightId(flightId);
        booking.setUserId(userId);
        booking.setSeats(seats);
        try { booking.setJourneyDate(LocalDate.parse(journeyDate)); }
        catch (DateTimeParseException e) {
            redirectAttributes.addFlashAttribute("error", "Invalid journey date.");
            return "redirect:/bookings/book/" + flightId;
        }

        // Build Ticket list
        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < seats; i++) {
            Ticket t = new Ticket();
            t.setPassengerName(passengerNames.get(i));
            t.setGender(genders.get(i));
            t.setAge(ages.get(i));
            tickets.add(t);
        }

        long bookingId;
        try {
            bookingId = bookingService.createBooking(booking, tickets);
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/bookings/book/" + flightId;
        }
        return "redirect:/bookings/confirmation/" + bookingId;
    }

    // ---- Booking confirmation page ------------------------------------------
    @GetMapping("/confirmation/{bookingId}")
    public String confirmation(@PathVariable("bookingId") long bookingId,
                               HttpSession session,
                               Model model) {
        if (session.getAttribute(AppConstants.SESSION_USER_ID) == null) {
            return "redirect:/login";
        }
        Booking booking = bookingService.getBookingById(bookingId);
        List<Ticket> tickets = bookingService.getTicketsByBookingId(bookingId);
        model.addAttribute("booking", booking);
        model.addAttribute("tickets", tickets);
        return "booking-confirmation";
    }

    // ---- Cancel booking ----------------------------------------------------
    @PostMapping("/cancel/{bookingId}")
    public String cancelBooking(@PathVariable("bookingId") long bookingId,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Long userId = (Long) session.getAttribute(AppConstants.SESSION_USER_ID);
        if (userId == null) return "redirect:/login";

        try {
            bookingService.cancelBooking(bookingId, userId);
            redirectAttributes.addFlashAttribute("success", "Booking cancelled successfully.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/user/my-bookings";
    }
}
