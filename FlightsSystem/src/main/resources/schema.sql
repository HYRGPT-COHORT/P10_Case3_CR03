-- ===========================================
-- Flight Reservation System - Database Schema
-- Run this in your MySQL client ONCE
-- ===========================================

CREATE DATABASE IF NOT EXISTS flights_db;
USE flights_db;


CREATE USER IF NOT EXISTS 'flights_app'@'localhost' IDENTIFIED BY 'navya123';
GRANT ALL PRIVILEGES ON flights_db.* TO 'flights_app'@'localhost';
FLUSH PRIVILEGES;

CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email   VARCHAR(100) NOT NULL,
  password VARCHAR(255) NOT NULL,
  role    VARCHAR(50) NOT NULL,
  UNIQUE KEY uk_users_email (email)
);

CREATE TABLE IF NOT EXISTS flight (
  flight_id       BIGINT PRIMARY KEY AUTO_INCREMENT,
  flight_number   VARCHAR(50) NOT NULL,
  source          VARCHAR(50) NOT NULL,
  destination     VARCHAR(50) NOT NULL,
  departure_time  DATETIME NOT NULL,
  arrival_time    DATETIME NOT NULL,
  capacity        INT NOT NULL,
  price_per_seat  DECIMAL(10,2) NOT NULL,
  UNIQUE KEY uk_flight_number (flight_number)
);

CREATE TABLE IF NOT EXISTS booking (
  booking_id   BIGINT PRIMARY KEY AUTO_INCREMENT,
  booking_date DATE NOT NULL,
  journey_date DATE NOT NULL,
  seats        INT NOT NULL,
  total_price  DECIMAL(10,2) NOT NULL,
  status       VARCHAR(50) NOT NULL,
  flight_id    BIGINT NOT NULL,
  user_id      BIGINT NOT NULL,
  KEY ix_booking_flight_id (flight_id),
  KEY ix_booking_user_id   (user_id),
  CONSTRAINT fk_booking_flight FOREIGN KEY (flight_id) REFERENCES flight(flight_id),
  CONSTRAINT fk_booking_user   FOREIGN KEY (user_id)   REFERENCES users(user_id)
);

CREATE TABLE IF NOT EXISTS ticket (
  pnr_no         BIGINT PRIMARY KEY AUTO_INCREMENT,
  passenger_name VARCHAR(50) NOT NULL,
  gender         VARCHAR(50),
  age            INT,
  journey_date   DATE NOT NULL,
  seat_no        VARCHAR(20),
  status         VARCHAR(50) NOT NULL,
  booking_id     BIGINT NOT NULL,
  KEY ix_ticket_booking_id (booking_id),
  CONSTRAINT fk_ticket_booking FOREIGN KEY (booking_id) REFERENCES booking(booking_id)
);

-- Seed an admin user (password: admin123)
INSERT IGNORE INTO users (email, password, role)
VALUES ('admin@flights.com', 'admin123', 'ADMIN');
