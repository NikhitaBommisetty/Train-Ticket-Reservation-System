package trainticketreservationproject.Service;

import trainticketreservationproject.DAO.UserDAO;
import trainticketreservationproject.Entity.User;

import java.sql.SQLException;
import java.util.Scanner;

public class UserManager {
    private UserDAO userDAO;
    private Scanner scanner;

    public UserManager(UserDAO userDAO) {
        this.userDAO = userDAO;
        this.scanner = new Scanner(System.in);
    }

    public boolean registerUser(String username, String password, String email) {
        try {
            // Check if username already exists
            if (userDAO.userExists(username)) {
                System.out.println("Username already exists. Please choose a different username.");
                System.out.print("Enter a new username: ");
                username = scanner.nextLine();
                return registerUser(username, password, email); // Recursive call to registerUser with new username
            }

            // Insert user into the database using the UserDAO instance
            userDAO.registerUser(username, password, email);
            System.out.println("User registered successfully.");
            return true;
        } catch (SQLException e) {
            System.out.println("Error registering user: " + e.getMessage());
            return false;
        }
    }

    public User authenticateUser(String username, String password) {
        try {
            // Retrieve user from the database using the UserDAO instance
            User user = userDAO.getUser(username);
            if (user != null && user.getPassword().equals(password)) {
                System.out.println("User authenticated successfully.");
                return user;
            } else {
                System.out.println("Invalid username or password.");
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Error authenticating user: " + e.getMessage());
            return null;
        }
    }
}
