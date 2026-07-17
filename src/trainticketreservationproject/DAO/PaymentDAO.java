package trainticketreservationproject.DAO;

import trainticketreservationproject.Entity.Payment;
import trainticketreservationproject.Service.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PaymentDAO {
    private final DatabaseManager databaseManager;

    public PaymentDAO(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    public boolean savePayment(Payment payment) {
        String query = "INSERT INTO Payments (username, amount, payment_method) VALUES (?, ?, ?)";

        Connection connection = databaseManager.getConnection();

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, payment.getUser().getUsername());
            preparedStatement.setDouble(2, payment.getAmount());
            preparedStatement.setString(3, payment.getPaymentMethod());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}