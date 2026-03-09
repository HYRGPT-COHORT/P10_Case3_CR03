package com.deloitte.fts.controller;

import com.deloitte.fts.config.AppConstants;
import com.deloitte.fts.model.Booking;
import com.deloitte.fts.model.FlightSearchForm;
import com.deloitte.fts.model.Ticket;
import com.deloitte.fts.service.BookingService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * Handles authenticated user pages:
 * - personal dashboard
 * - my bookings
 * - my tickets
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isUser(session)) return "redirect:/login";
        String email = (String) session.getAttribute(AppConstants.SESSION_USER_EMAIL);
        model.addAttribute("userEmail",  email);
        model.addAttribute("searchForm", new FlightSearchForm());
        return "user-dashboard";
    }

    @GetMapping("/my-bookings")
    public String myBookings(HttpSession session, Model model) {
        if (!isUser(session)) return "redirect:/login";
        long userId = (Long) session.getAttribute(AppConstants.SESSION_USER_ID);
        List<Booking> bookings = bookingService.getBookingsByUserId(userId);
        model.addAttribute("bookings", bookings);
        return "my-bookings";
    }

    @GetMapping("/my-tickets")
    public String myTickets(HttpSession session, Model model) {
        if (!isUser(session)) return "redirect:/login";
        long userId = (Long) session.getAttribute(AppConstants.SESSION_USER_ID);
        List<Ticket> tickets = bookingService.getTicketsByUserId(userId);
        model.addAttribute("tickets", tickets);
        return "view-tickets";
    }

    // ---- Helper -----------------------------------------------------------
    private boolean isUser(HttpSession session) {
        return session.getAttribute(AppConstants.SESSION_USER_ID) != null;
    }
}
