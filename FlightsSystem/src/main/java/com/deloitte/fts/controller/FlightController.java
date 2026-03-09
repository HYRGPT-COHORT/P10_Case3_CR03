package com.deloitte.fts.controller;

import com.deloitte.fts.model.Flight;
import com.deloitte.fts.model.FlightSearchForm;
import com.deloitte.fts.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

/**
 * Handles the public flight search.
 */
@Controller
public class FlightController {

    @Autowired
    private FlightService flightService;

    /** Process the search form submitted from the home page. */
    @PostMapping("/flights/search")
    public String search(@Valid @ModelAttribute("searchForm") FlightSearchForm form,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            return "home";
        }
        List<Flight> results = flightService.searchFlights(form.getSource(), form.getDestination());
        model.addAttribute("flights",     results);
        model.addAttribute("source",      form.getSource());
        model.addAttribute("destination", form.getDestination());
        return "flight-results";
    }
}
