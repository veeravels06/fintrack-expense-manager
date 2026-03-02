-- Run this SQL script in MySQL to create a new user for FinTrack
-- You can run this in MySQL Workbench or MySQL Command Line Client

-- Create a new database user
CREATE USER IF NOT EXISTS 'fintrack_user'@'localhost' IDENTIFIED BY 'fintrack123';

-- Create the database
CREATE DATABASE IF NOT EXISTS fintrack_db;

-- Grant all privileges on the fintrack_db database to the new user
GRANT ALL PRIVILEGES ON fintrack_db.* TO 'fintrack_user'@'localhost';

-- Apply the changes
FLUSH PRIVILEGES;

-- Verify the user was created
SELECT User, Host FROM mysql.user WHERE User = 'fintrack_user';
