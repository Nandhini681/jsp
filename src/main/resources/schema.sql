-- Hotel Booking System Database Schema
-- Run this script in MySQL before starting the application

CREATE DATABASE IF NOT EXISTS hotel_booking_db;
USE hotel_booking_db;

-- Rooms Table
CREATE TABLE IF NOT EXISTS rooms (
    id INT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(10) NOT NULL UNIQUE,
    room_type ENUM('Single', 'Double', 'Deluxe', 'Suite', 'Presidential') NOT NULL,
    price_per_night DECIMAL(10, 2) NOT NULL,
    capacity INT NOT NULL,
    description TEXT,
    amenities TEXT,
    status ENUM('Available', 'Occupied', 'Maintenance') DEFAULT 'Available',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bookings Table
CREATE TABLE IF NOT EXISTS bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    booking_ref VARCHAR(20) NOT NULL UNIQUE,
    guest_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    room_type ENUM('Single', 'Double', 'Deluxe', 'Suite', 'Presidential') NOT NULL,
    room_number VARCHAR(10),
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    num_guests INT NOT NULL DEFAULT 1,
    total_amount DECIMAL(10, 2),
    special_requests TEXT,
    booking_status ENUM('Pending', 'Confirmed', 'Checked-In', 'Checked-Out', 'Cancelled') DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample rooms
INSERT INTO rooms (room_number, room_type, price_per_night, capacity, description, amenities) VALUES
('101', 'Single', 2999.00, 1, 'Cozy single room with city view', 'WiFi, AC, TV, Mini-bar'),
('102', 'Single', 2999.00, 1, 'Comfortable single room on 1st floor', 'WiFi, AC, TV'),
('201', 'Double', 4999.00, 2, 'Spacious double room with balcony', 'WiFi, AC, TV, Mini-bar, Balcony'),
('202', 'Double', 4999.00, 2, 'Modern double room with garden view', 'WiFi, AC, TV, Mini-bar'),
('301', 'Deluxe', 7999.00, 2, 'Deluxe room with panoramic city view', 'WiFi, AC, Smart TV, Mini-bar, Jacuzzi'),
('302', 'Deluxe', 7999.00, 3, 'Deluxe room with sea view', 'WiFi, AC, Smart TV, Mini-bar, Balcony'),
('401', 'Suite', 14999.00, 4, 'Luxurious suite with living room', 'WiFi, AC, Smart TV, Full Kitchen, Jacuzzi, Lounge'),
('501', 'Presidential', 29999.00, 6, 'The pinnacle of luxury - Presidential Suite', 'WiFi, AC, Smart TVs, Full Kitchen, Private Pool, Butler Service');

-- Insert sample bookings
INSERT INTO bookings (booking_ref, guest_name, email, phone, room_type, room_number, check_in_date, check_out_date, num_guests, total_amount, special_requests, booking_status) VALUES
('HBS-2024-0001', 'Rajesh Kumar', 'rajesh@email.com', '9876543210', 'Deluxe', '301', '2026-04-25', '2026-04-28', 2, 23997.00, 'Late check-in at 11 PM', 'Confirmed'),
('HBS-2024-0002', 'Priya Sharma', 'priya@email.com', '9876543211', 'Suite', '401', '2026-04-26', '2026-04-30', 4, 59996.00, 'Honeymoon couple - special decoration please', 'Confirmed'),
('HBS-2024-0003', 'Amit Patel', 'amit@email.com', '9876543212', 'Single', '101', '2026-04-22', '2026-04-24', 1, 5998.00, NULL, 'Checked-In'),
('HBS-2024-0004', 'Sneha Iyer', 'sneha@email.com', '9876543213', 'Double', '201', '2026-04-28', '2026-05-02', 2, 19996.00, 'Vegetarian meals only', 'Pending');
