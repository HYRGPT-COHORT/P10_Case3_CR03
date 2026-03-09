package com.deloitte.fts.controller;

import com.deloitte.fts.config.AppConstants;
import com.deloitte.fts.model.Booking;
import com.deloitte.fts.model.Flight;
import com.deloitte.fts.service.AdminService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Admin-only operations: dashboard, manage flights, view all bookings.
 * Every handler begins with a role guard — non-admins are redirected to /login.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private AdminService   adminService;

    // ---- Dashboard --------------------------------------------------------
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        List<Flight>  flights  = adminService.getAllFlights();
        List<Booking> bookings = adminService.getAllBookings().stream()
            .filter(b -> AppConstants.STATUS_BOOKED.equalsIgnoreCase(b.getStatus()))
            .collect(Collectors.toList());
        model.addAttribute("totalFlights",flights.size());
        model.addAttribute("totalBookings",bookings.size());
        model.addAttribute("recentBookings",
                bookings.size() > 5 ? bookings.subList(0, 5) : bookings);
        return "admin-dashboard";
    }

    // ---- View all flights --------------------------------------------------
    @GetMapping("/flights")
        public String viewFlights(HttpSession session,
                      @RequestParam(value = "tab", required = false, defaultValue = "upcoming") String tab,
                      Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        List<Booking> bookedJourneys = adminService.getAllBookings().stream()
            .filter(b -> AppConstants.STATUS_BOOKED.equalsIgnoreCase(b.getStatus()))
            .filter(b -> b.getJourneyDate() != null)
            .sorted(Comparator.comparing(Booking::getJourneyDate))
            .collect(Collectors.toList());

        LocalDate today = LocalDate.now();
        List<Booking> upcomingJourneys = bookedJourneys.stream()
            .filter(b -> !b.getJourneyDate().isBefore(today))
            .collect(Collectors.toList());
        List<Booking> completedJourneys = bookedJourneys.stream()
            .filter(b -> b.getJourneyDate().isBefore(today))
            .sorted(Comparator.comparing(Booking::getJourneyDate).reversed())
            .collect(Collectors.toList());

        String activeTab = "completed".equalsIgnoreCase(tab) ? "completed" : "upcoming";
        model.addAttribute("activeTab", activeTab);
        model.addAttribute("upcomingJourneys", upcomingJourneys);
        model.addAttribute("completedJourneys", completedJourneys);
        return "view-flights";
    }

    // ---- Add flight -------------------------------------------------------
    @GetMapping("/flights/add")
    public String showAddFlight(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";
        model.addAttribute("flight", new Flight());
        return "add-flight";
    }

    @PostMapping("/flights/add")
    public String addFlight(@Valid @ModelAttribute("flight") Flight flight,
                            BindingResult bindingResult,
                            HttpSession session,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) return "redirect:/login";

        if (!bindingResult.hasFieldErrors("departureTimeInput") && !bindingResult.hasFieldErrors("arrivalTimeInput")) {
            try {
                LocalDate today = LocalDate.now();
                LocalTime depTime = LocalTime.parse(flight.getDepartureTimeInput());
                LocalTime arrTime = LocalTime.parse(flight.getArrivalTimeInput());
                flight.setDepartureTime(LocalDateTime.of(today, depTime));
                flight.setArrivalTime(LocalDateTime.of(today, arrTime));
            } catch (DateTimeParseException ex) {
                model.addAttribute("error", "Please enter valid departure and arrival times.");
                return "add-flight";
            }
        }

        if (bindingResult.hasErrors()) {
            return "add-flight";
        }
        if (flight.getDepartureTime() != null && flight.getArrivalTime() != null
                && !flight.getArrivalTime().isAfter(flight.getDepartureTime())) {
            model.addAttribute("error", "Arrival time must be after departure time.");
            return "add-flight";
        }

        try {
            adminService.addFlight(flight);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "add-flight";
        }

        redirectAttributes.addFlashAttribute("success", "Flight added successfully!");
        return "redirect:/admin/flights";
    }

    // ---- Delete flight ----------------------------------------------------
    @PostMapping("/flights/delete/{flightId}")
    public String deleteFlight(@PathVariable("flightId") long flightId,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) return "redirect:/login";
        try {
            adminService.deleteFlight(flightId);
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/admin/flights";
        }
        redirectAttributes.addFlashAttribute("success", "Flight deleted.");
        return "redirect:/admin/flights";
    }

    // ---- View all bookings ------------------------------------------------
    @GetMapping("/bookings")
    public String viewBookings(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";
        model.addAttribute("bookings", adminService.getAllBookings());
        return "my-bookings";
    }

    // ---- Helper -----------------------------------------------------------
    private boolean isAdmin(HttpSession session) {
        return AppConstants.ROLE_ADMIN.equals(
                session.getAttribute(AppConstants.SESSION_USER_ROLE));
    }
}
