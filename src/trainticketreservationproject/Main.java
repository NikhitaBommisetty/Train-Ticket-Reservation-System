package trainticketreservationproject;
import trainticketreservationproject.Entity.*;
import trainticketreservationproject.Service.*;
import trainticketreservationproject.DAO.BookingDAO;
import trainticketreservationproject.DAO.PaymentDAO;
import trainticketreservationproject.DAO.UserDAO;


import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            DatabaseManager databaseManager = new DatabaseManager();

            BookingDAO bookingDAO = new BookingDAO(databaseManager);
            bookingDAO.populateSeats();

            UserDAO userDAO = new UserDAO(databaseManager.getConnection());
            UserManager userManager = new UserManager(userDAO);

            BookingManager bookingManager = new BookingManager(databaseManager);
            PaymentManager paymentManager = new PaymentManager();
            PaymentDAO paymentDAO = new PaymentDAO(databaseManager);
            SeatManager seatManager = new SeatManager(databaseManager);

            User authenticatedUser = registerOrAuthenticateUser(userManager, scanner);

            if (authenticatedUser == null) {
                System.out.println("User registration or authentication failed.");
                return;
            }

            java.sql.Date travelDate = getTravelDate(scanner);

            if (travelDate == null) {
                return;
            }

            System.out.print("Enter destination: ");
            String destination = scanner.nextLine();

            List<Train> availableTrains =
                    bookingManager.searchTrains(travelDate, destination);

            System.out.println("Available trains: " + availableTrains.size());

            if (availableTrains.isEmpty()) {
                System.out.println("No trains available.");
                return;
            }

            Train selectedTrain = availableTrains.get(0);

            double pricePerSeat = selectedTrain.getPrice();

            List<Seat> availableSeatList =
                    seatManager.getAvailableSeats(selectedTrain.getTrainId());

            int availableSeats = availableSeatList.size();

            System.out.println("Available seats : " + availableSeats);

            if (availableSeats == 0) {
                System.out.println("No seats available.");
                return;
            }

            System.out.print("Enter number of seats to book: ");
            int numberOfSeats = scanner.nextInt();
            scanner.nextLine();

            if (numberOfSeats > availableSeats) {
                System.out.println("Not enough seats available.");
                return;
            }

            try {

                List<Seat> seatsToBook =
                        availableSeatList.subList(0, numberOfSeats);

                double totalAmount = numberOfSeats * pricePerSeat;

                System.out.println("\nTotal Fare : Rs. " + totalAmount);

                System.out.print("Enter payment method: ");
                String paymentMethod = scanner.nextLine();

                Payment payment =
                        new Payment(authenticatedUser,
                                totalAmount,
                                paymentMethod);

                boolean paymentProcessed =
                        paymentManager.processPayment(payment);

                if (!paymentProcessed) {
                    System.out.println("Payment failed.");
                    System.out.println("Booking cancelled.");
                    return;
                }

                if (!paymentDAO.savePayment(payment)) {
                    System.out.println("Failed to save payment details.");
                    return;
                }

                boolean reservation =
                        bookingManager.makeReservation(
                                authenticatedUser,
                                selectedTrain,
                                seatsToBook);

                if (!reservation) {
                    System.out.println("Reservation failed.");
                    return;
                }

                System.out.println();
                System.out.println("====================================");
                System.out.println("      BOOKING CONFIRMED");
                System.out.println("====================================");
                System.out.println("Passenger   : " + authenticatedUser.getUsername());
                System.out.println("Train       : " + selectedTrain.getTrainName());
                System.out.println("Destination : " + selectedTrain.getDestination());
                System.out.println("Travel Date : " + travelDate);
                System.out.println("Seats       : " + numberOfSeats);
                System.out.println("Amount      : Rs. " + totalAmount);
                System.out.println("====================================");


            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();

        } finally {

            scanner.close();

        }
    }

    private static java.sql.Date getTravelDate(Scanner scanner) {

        System.out.print("Enter travel date (yyyy-MM-dd): ");

        String dateString = scanner.nextLine();

        try {

            LocalDate travelDate = LocalDate.parse(dateString);
            return java.sql.Date.valueOf(travelDate);

        } catch (DateTimeParseException e) {

            System.out.println("Invalid date format.");
            return null;

        }
    }

    private static User registerOrAuthenticateUser(UserManager userManager,
                                                    Scanner scanner) {

        System.out.print("Do you want to Register (R) or Authenticate (A)? ");

        String choice = scanner.nextLine().trim().toUpperCase();

        if (choice.equals("R")) {

            while (true) {

                System.out.print("Enter username: ");
                String username = scanner.nextLine();

                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                System.out.print("Enter email: ");
                String email = scanner.nextLine();

                if (userManager.registerUser(username, password, email)) {
                    return userManager.authenticateUser(username, password);
                }

                System.out.println("Registration failed. Try again.");
            }

        } else if (choice.equals("A")) {

            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            return userManager.authenticateUser(username, password);

        } else {

            System.out.println("Invalid choice.");
            return null;

        }
    }
}