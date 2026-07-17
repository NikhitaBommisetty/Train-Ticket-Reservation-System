-- ============================================
-- Train Ticket Reservation System Database
-- ============================================

DROP DATABASE IF EXISTS trainticket;
CREATE DATABASE trainticket;
USE trainticket;

-- ============================================
-- USER TABLE
-- ============================================

CREATE TABLE User (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
);

-- ============================================
-- TRAIN TABLE
-- ============================================

CREATE TABLE Train (
    trainId INT AUTO_INCREMENT PRIMARY KEY,
    trainName VARCHAR(100) NOT NULL,
    departureDate DATE NOT NULL,
    destination VARCHAR(100) NOT NULL,
    totalSeats INT NOT NULL,
    price DOUBLE NOT NULL
);

-- ============================================
-- SEAT TABLE
-- ============================================

CREATE TABLE Seat (
    seatNumber INT,
    trainId INT,
    isBooked BOOLEAN DEFAULT FALSE,
    PRIMARY KEY (seatNumber, trainId),
    FOREIGN KEY (trainId)
        REFERENCES Train(trainId)
        ON DELETE CASCADE
);

-- ============================================
-- RESERVATION TABLE
-- ============================================

CREATE TABLE Reservation (
    reservationId INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    trainId INT,

    FOREIGN KEY (username)
        REFERENCES User(username)
        ON DELETE CASCADE,

    FOREIGN KEY (trainId)
        REFERENCES Train(trainId)
        ON DELETE CASCADE
);

-- ============================================
-- BOOKED SEATS TABLE
-- ============================================

CREATE TABLE BookedSeat (
    reservationId INT,
    seatNumber INT,
    trainId INT,

    PRIMARY KEY (reservationId, seatNumber),

    FOREIGN KEY (reservationId)
        REFERENCES Reservation(reservationId)
        ON DELETE CASCADE,

    FOREIGN KEY (seatNumber, trainId)
        REFERENCES Seat(seatNumber, trainId)
        ON DELETE CASCADE
);

-- ============================================
-- PAYMENTS TABLE
-- ============================================

CREATE TABLE payments (
    transaction_id INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    amount DOUBLE NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    PRIMARY KEY (transaction_id),
    FOREIGN KEY (username) REFERENCES User(username)
);

-- ============================================
-- SAMPLE USERS
-- ============================================

INSERT INTO User VALUES
('john_doe','password123','john.doe@example.com'),
('nikhita','nikhita123','nikhita@gmail.com'),
('bhanu','bhanu123','bhanu@gmail.com');

-- ============================================
-- SAMPLE TRAINS
-- ============================================

INSERT INTO Train(trainName,departureDate,destination,totalSeats,price)
VALUES
('Express','2026-07-20','City A',100,50.00),
('Superfast','2026-07-20','City B',150,75.00),
('Local','2026-07-20','City C',200,40.00);

-- ============================================
-- SAMPLE SEATS
-- ============================================

INSERT INTO Seat VALUES
(1,1,FALSE),(2,1,FALSE),(3,1,FALSE),(4,1,FALSE),(5,1,FALSE),
(1,2,FALSE),(2,2,FALSE),(3,2,FALSE),
(1,3,FALSE),(2,3,FALSE);

-- ============================================
-- SAMPLE RESERVATION
-- ============================================

INSERT INTO Reservation(username,trainId)
VALUES
('john_doe',1);

INSERT INTO BookedSeat
VALUES
(1,1,1),
(1,2,1);

UPDATE Seat
SET isBooked = TRUE
WHERE trainId = 1
AND seatNumber IN (1,2);

-- ============================================
-- SAMPLE PAYMENT
-- ============================================

INSERT INTO payments
VALUES
(123456,'john_doe',100.00,'Credit Card');