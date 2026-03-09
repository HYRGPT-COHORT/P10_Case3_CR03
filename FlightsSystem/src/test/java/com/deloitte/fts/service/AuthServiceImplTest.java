package com.deloitte.fts.service;

import com.deloitte.fts.dao.UserDao;
import com.deloitte.fts.dto.LoginRequest;
import com.deloitte.fts.dto.SignupRequest;
import com.deloitte.fts.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@DisplayName("AuthServiceImpl Unit Tests")
class AuthServiceImplTest {

        @Mock
        
        private UserDao userDao;

        @InjectMocks
        private AuthServiceImpl authService;

        @BeforeEach
        void setUp() {
                MockitoAnnotations.openMocks(this);
        }

        @Test
        @DisplayName("register - success")
        void registerSuccess() {
                SignupRequest request = new SignupRequest();
                request.setEmail("new@example.com");
                request.setPassword("password123");
                request.setConfirmPassword("password123");
                request.setRole("USER");

                when(userDao.findByEmail("new@example.com")).thenReturn(Optional.empty());
                when(userDao.save(any(User.class))).thenReturn(1L);

                authService.register(request);

                verify(userDao).save(any(User.class));
        }

        @Test
        @DisplayName("register - fail when passwords do not match")
        void registerFailPasswordsMismatch() {
                SignupRequest request = new SignupRequest();
                request.setEmail("new@example.com");
                request.setPassword("password123");
                request.setConfirmPassword("different");
                request.setRole("USER");

                IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                                () -> authService.register(request));

                assertEquals("Passwords do not match.", ex.getMessage());
                verify(userDao, never()).save(any(User.class));
        }

        @Test
        @DisplayName("register - fail when email already exists")
        void registerFailDuplicateEmail() {
                SignupRequest request = new SignupRequest();
                request.setEmail("existing@example.com");
                request.setPassword("password123");
                request.setConfirmPassword("password123");
                request.setRole("USER");

                User existing = new User();
                existing.setEmail("existing@example.com");
                when(userDao.findByEmail("existing@example.com")).thenReturn(Optional.of(existing));

                IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                                () -> authService.register(request));

                assertEquals("An account with this email already exists.", ex.getMessage());
                verify(userDao, never()).save(any(User.class));
        }

        @Test
        @DisplayName("login - success")
        void loginSuccess() {
                User user = new User();
                user.setUserId(1L);
                user.setEmail("test@example.com");
                user.setPassword("password123");
                user.setRole("USER");
                when(userDao.findByEmail("test@example.com")).thenReturn(Optional.of(user));

                LoginRequest request = new LoginRequest();
                request.setEmail("test@example.com");
                request.setPassword("password123");
                request.setRole("USER");

                User loggedIn = authService.login(request);

                assertEquals(1L, loggedIn.getUserId());
                assertEquals("test@example.com", loggedIn.getEmail());
                assertEquals("USER", loggedIn.getRole());
        }

        @Test
        @DisplayName("login - fail when user not found")
        void loginFailUserNotFound() {
                when(userDao.findByEmail("missing@example.com")).thenReturn(Optional.empty());

                LoginRequest request = new LoginRequest();
                request.setEmail("missing@example.com");
                request.setPassword("password123");
                request.setRole("USER");

                IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                                () -> authService.login(request));

                assertEquals("Invalid email or password.", ex.getMessage());
        }

        @Test
        @DisplayName("login - fail when password incorrect")
        void loginFailIncorrectPassword() {
                User user = new User();
                user.setUserId(1L);
                user.setEmail("test@example.com");
                user.setPassword("password123");
                user.setRole("USER");
                when(userDao.findByEmail("test@example.com")).thenReturn(Optional.of(user));

                LoginRequest request = new LoginRequest();
                request.setEmail("test@example.com");
                request.setPassword("wrong-password");
                request.setRole("USER");

                IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                                () -> authService.login(request));

                assertEquals("Invalid email or password.", ex.getMessage());
        }

        @Test
        @DisplayName("login - fail when role does not match")
        void loginFailRoleMismatch() {
                User user = new User();
                user.setUserId(1L);
                user.setEmail("test@example.com");
                user.setPassword("password123");
                user.setRole("USER");
                when(userDao.findByEmail("test@example.com")).thenReturn(Optional.of(user));

                LoginRequest request = new LoginRequest();
                request.setEmail("test@example.com");
                request.setPassword("password123");
                request.setRole("ADMIN");

                IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                                () -> authService.login(request));

                assertTrue(ex.getMessage().contains("Selected role does not match"));
        }
}