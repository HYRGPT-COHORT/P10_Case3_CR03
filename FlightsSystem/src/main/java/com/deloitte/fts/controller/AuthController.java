package com.deloitte.fts.controller;

import com.deloitte.fts.config.AppConstants;
import com.deloitte.fts.dto.LoginRequest;
import com.deloitte.fts.dto.SignupRequest;
import com.deloitte.fts.model.User;
import com.deloitte.fts.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Handles user registration, login, and logout.
 */
@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    // ---- Sign-up ----------------------------------------------------------
    @GetMapping("/signup")
    public String showSignup(Model model) {
        model.addAttribute("signupRequest", new SignupRequest());
        return "signup";
    }

    @PostMapping("/signup")
    public String processSignup(@Valid @ModelAttribute("signupRequest") SignupRequest request,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        if (bindingResult.hasErrors()) {
            return "signup";
        }
        try {
            authService.register(request);
            redirectAttributes.addFlashAttribute("success",
                    "Registration successful! Please login.");
            return "redirect:/login";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "signup";
        }
    }

    // ---- Login ------------------------------------------------------------
    @GetMapping("/login")
    public String showLogin(Model model, HttpSession session) {
        // If already logged in, redirect to dashboard
        if (session.getAttribute(AppConstants.SESSION_USER_ID) != null) {
            return dashboardRedirect(session);
        }
        model.addAttribute("loginRequest", new LoginRequest());
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@Valid @ModelAttribute("loginRequest") LoginRequest request,
                               BindingResult bindingResult,
                               HttpSession session,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (bindingResult.hasErrors()) {
            return "login";
        }
        try {
            User user = authService.login(request);

            // Store authentication info in session
            session.setAttribute(AppConstants.SESSION_USER_ID,    user.getUserId());
            session.setAttribute(AppConstants.SESSION_USER_EMAIL, user.getEmail());
            session.setAttribute(AppConstants.SESSION_USER_ROLE,  user.getRole());

            return dashboardRedirect(session);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "login";
        }
    }

    // ---- Logout -----------------------------------------------------------
    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "You have been logged out.");
        return "redirect:/login";
    }

    // ---- Helper -----------------------------------------------------------
    private String dashboardRedirect(HttpSession session) {
        String role = (String) session.getAttribute(AppConstants.SESSION_USER_ROLE);
        return AppConstants.ROLE_ADMIN.equals(role)
                ? "redirect:/admin/dashboard"
                : "redirect:/user/dashboard";
    }
}
