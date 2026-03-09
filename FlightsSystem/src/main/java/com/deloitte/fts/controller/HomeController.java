package com.deloitte.fts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.deloitte.fts.model.FlightSearchForm;

/**
 * Handles the application home page.
 * The home page contains the flight search widget.
 */
@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("searchForm", new FlightSearchForm());
        return "home";
    }
}
