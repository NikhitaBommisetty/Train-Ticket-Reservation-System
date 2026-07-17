# 🚆 Train Ticket Reservation System

A Java-based console application for managing train ticket reservations using **JDBC** and **MySQL**. The system allows users to register, log in, search for trains, book seats, make payments, and manage reservations through a simple command-line interface.

---

## 📌 Features

- User Registration & Login
- Search Trains by Source, Destination, and Date
- View Seat Availability
- Book Train Tickets
- Payment Simulation
- Reservation Management
- Cancel Reservations
- MySQL Database Integration using JDBC

---

## 🛠️ Technologies Used

- Java
- JDBC
- MySQL
- SQL
- Eclipse IDE

---

## 📂 Project Structure

```
Train-Ticket-Reservation-System/
│
├── src/
│   ├── DAO/
│   ├── Database/
│   ├── Entity/
│   ├── Service/
│   ├── Utils/
│   └── Main.java
│
├── Database.sql
├── README.md
└── .gitignore
```

---

## ⚙️ Database Setup

1. Install MySQL.
2. Create a new database.

```sql
CREATE DATABASE TrainReservationSystem;
```

3. Execute the provided `Database.sql` file.

4. Update the database credentials in your database connection class.

Example:

```java
String url = "jdbc:mysql://localhost:3306/TrainReservationSystem";
String username = "root";
String password = "your_password";
```

---

## ▶️ How to Run

1. Clone the repository.

```bash
git clone https://github.com/NikhitaBommisetty/Train-Ticket-Reservation-System.git
```

2. Import the project into Eclipse (or any Java IDE).

3. Add the MySQL JDBC Driver to the project.

4. Configure your database credentials.

5. Run:

```
Main.java
```

---

## 📖 Functionalities

- Register a new user
- Login securely
- Search available trains
- Check seat availability
- Book tickets
- Make payments
- View booking details
- Cancel reservations

---

## 🗄️ Database Tables

- User
- Train
- Station
- Seat
- Reservation
- BookedSeat
- Payments

---

## 📷 Sample Output

```
========= Train Ticket Reservation System =========

1. Register
2. Login
3. Search Trains
4. Book Ticket
5. View Reservations
6. Cancel Reservation
7. Exit
```

---

## 🚀 Future Enhancements

- PDF Ticket Generation
- Email Confirmation
- Online Payment Gateway Integration
- Admin Dashboard
- Train Schedule Management
- GUI using JavaFX or Swing

---

## 👩‍💻 Author

**Bommisetty Nikhita**

Final Year B.Tech (Hons.) Computer Science (Artificial Intelligence)

Amrita Vishwa Vidyapeetham

---

## 📄 License

This project is licensed under the MIT License.