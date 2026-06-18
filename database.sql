-- Database Creation
CREATE DATABASE IF NOT EXISTS voting_db;
USE voting_db;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'USER',
    voted BOOLEAN DEFAULT FALSE
);

-- Candidates Table
CREATE TABLE IF NOT EXISTS candidates (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    party VARCHAR(100) NOT NULL,
    votes INT DEFAULT 0
);

-- Sample Data for Candidates
INSERT INTO candidates (name, party, votes) VALUES ('John Doe', 'Liberal Party', 0);
INSERT INTO candidates (name, party, votes) VALUES ('Jane Smith', 'Conservative Party', 0);
INSERT INTO candidates (name, party, votes) VALUES ('Mike Johnson', 'Green Party', 0);

-- Sample Data for Admin (password: admin123)
-- Note: In real app, passwords should be hashed. For this project, we'll use simple validation.
INSERT INTO users (name, email, password, role, voted) VALUES ('Admin', 'admin@voting.com', 'admin123', 'ADMIN', FALSE);
