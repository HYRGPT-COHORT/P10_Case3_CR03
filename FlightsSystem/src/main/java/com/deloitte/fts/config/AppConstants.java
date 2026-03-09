package com.deloitte.fts.config;
/**
 * Application-wide constants.
 * Centralises string literals used in session, roles, and statuses.
 */
public final class AppConstants {
	private AppConstants() { 
    	/* utility class */ 
		}
// ---- Roles ----
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_USER = "USER";
// ---- Booking / Ticket Status ----
    public static final String STATUS_BOOKED = "BOOKED";
    public static final String STATUS_CANCELLED = "CANCELLED";
// ---- Gender Options ----
    public static final String GENDER_MALE = "MALE";
    public static final String GENDER_FEMALE = "FEMALE";
    public static final String GENDER_OTHER = "OTHER";
// ---- HttpSession attribute keys ----
    public static final String SESSION_USER_ID = "userId";
    public static final String SESSION_USER_EMAIL = "userEmail";
    public static final String SESSION_USER_ROLE = "userRole";
}

