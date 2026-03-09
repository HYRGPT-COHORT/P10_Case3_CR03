package com.deloitte.fts.service;

import com.deloitte.fts.dto.LoginRequest;
import com.deloitte.fts.dto.SignupRequest;
import com.deloitte.fts.model.User;

/** Authentication operations: register and login. */
public interface AuthService {

    /** Register a new user. Throws {@code BusinessException} on duplicate email or mismatched passwords. */
    void register(SignupRequest request);

    /**
     * Validate credentials and return the authenticated {@link User}.
     * Throws {@code BusinessException} if credentials are invalid.
     */
    User login(LoginRequest request);
}
