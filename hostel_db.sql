-- ============================================================
-- Hostel Room Management System - MySQL Database Script
-- ============================================================
-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS hostel_db;

-- Step 2: Select the database
USE hostel_db;

-- Step 3: Create the rooms table
CREATE TABLE IF NOT EXISTS rooms (
    room_id       INT AUTO_INCREMENT PRIMARY KEY,  -- Auto-generated unique ID
    room_number   VARCHAR(10)  NOT NULL UNIQUE,    -- e.g. "101", "A-202"
    room_type     VARCHAR(50)  NOT NULL,           -- e.g. "Single", "Double", "Triple"
    capacity      INT          NOT NULL,           -- Maximum beds in the room
    occupied_beds INT          NOT NULL DEFAULT 0, -- Currently occupied beds
    status        VARCHAR(20)  NOT NULL DEFAULT 'Available' -- "Available" or "Full"
);

-- ============================================================
-- Sample Data (optional - remove if not needed)
-- ============================================================
INSERT INTO rooms (room_number, room_type, capacity, occupied_beds, status) VALUES
('101', 'Single',  1, 0, 'Available'),
('102', 'Double',  2, 1, 'Available'),
('103', 'Triple',  3, 3, 'Full'),
('104', 'Double',  2, 2, 'Full'),
('105', 'Single',  1, 0, 'Available');
