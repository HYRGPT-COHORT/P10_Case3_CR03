package com.deloitte.fts.service;

import com.deloitte.fts.config.AppConstants;
import com.deloitte.fts.dao.UserDao;
import com.deloitte.fts.dto.LoginRequest;
import com.deloitte.fts.dto.SignupRequest;
import com.deloitte.fts.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of {@link AuthService}.
 * Note: passwords are stored as plain text.
 */
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserDao userDao;

    @Override
    @Transactional
    public void register(SignupRequest request) {
        // 1. Password match check
        if (!request.passwordsMatch()) {
            throw new IllegalArgumentException("Passwords do not match.");
        }

        // 2. Duplicate email check
        Optional<User> existing = userDao.findByEmail(request.getEmail());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }

        // 3. Persist new user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());   // plain text (academic)
        String selectedRole = request.getRole() == null ? "" : request.getRole().trim().toUpperCase();
        if (!AppConstants.ROLE_ADMIN.equals(selectedRole) && !AppConstants.ROLE_USER.equals(selectedRole)) {
            throw new IllegalArgumentException("Invalid role selected.");
        }
        user.setRole(selectedRole);
        userDao.save(user);
    }

    @Override
    public User login(LoginRequest request) {
        Optional<User> optional = userDao.findByEmail(request.getEmail());
        if (!optional.isPresent()) {
            throw new IllegalArgumentException("Invalid email or password.");
        }
        User user = optional.get();
        if (!user.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password.");
        }
        String selectedRole = request.getRole() == null ? "" : request.getRole().trim().toUpperCase();
        if (!user.getRole().equalsIgnoreCase(selectedRole)) {
            throw new IllegalArgumentException("Selected role does not match this account.");
        }
        return user;
    }
}
