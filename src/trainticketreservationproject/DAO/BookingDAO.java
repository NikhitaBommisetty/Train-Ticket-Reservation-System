package trainticketreservationproject.DAO;

import trainticketreservationproject.Entity.Reservation;
import trainticketreservationproject.Entity.Seat;
import trainticketreservationproject.Entity.Train;
import trainticketreservationproject.Service.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BookingDAO {
    private final DatabaseManager databaseManager;

    public BookingDAO(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    public List<Train> getTrainsByDestinationAndDate(Date departureDate, String destination) throws SQLException {
        String sql = "SELECT * FROM Train WHERE departureDate = ? AND destination = ?";
        try (PreparedStatement statement = databaseManager.getConnection().prepareStatement(sql)) {
            statement.setDate(1, new java.sql.Date(departureDate.getTime()));
            statement.setString(2, destination);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Train> trains = new ArrayList<>();
                while (resultSet.next()) {
                    Train train = new Train(
                            resultSet.getInt("trainId"),
                            resultSet.getString("trainName"),
                            resultSet.getDate("departureDate"),
                            resultSet.getString("destination"),
                            resultSet.getInt("totalSeats"),
                            resultSet.getDouble("price")
                    );
                    trains.add(train);
                }
                return trains;
            }
        }
    }

    public void insertReservation(Reservation reservation) throws SQLException {
        String sql = "INSERT INTO Reservation (username, trainId) VALUES (?, ?)";
        try (PreparedStatement statement = databaseManager.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, reservation.getUser().getUsername());
            statement.setInt(2, reservation.getTrain().getTrainId());
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    reservation.setReservationId(generatedKeys.getInt(1));
                }
            }
        }
    }
    public List<Train> getAllTrains() throws SQLException {
        List<Train> trains = new ArrayList<>();
        String sql = "SELECT * FROM Train";
        try (PreparedStatement statement = databaseManager.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Train train = new Train(
                        resultSet.getInt("trainId"),
                        resultSet.getString("trainName"),
                        resultSet.getDate("departureDate"),
                        resultSet.getString("destination"),
                        resultSet.getInt("totalSeats"),
                        resultSet.getDouble("price")
                );
                trains.add(train);
            }
        }
        return trains;
    }
    public void populateSeats() {
        String checkQuery = "SELECT COUNT(*) FROM Seat WHERE seatNumber = ? AND trainId = ?";
        String insertQuery = "INSERT INTO Seat (seatNumber, trainId) VALUES (?, ?)";

        try (PreparedStatement checkStatement = databaseManager.prepareStatement(checkQuery);
             PreparedStatement insertStatement = databaseManager.prepareStatement(insertQuery)) {

            List<Train> trains = getAllTrains();
            for (Train train : trains) {
                int totalSeats = train.getTotalSeats();
                for (int seatNumber = 1; seatNumber <= totalSeats; seatNumber++) {
                    // Check if the seat already exists
                    checkStatement.setInt(1, seatNumber);
                    checkStatement.setInt(2, train.getTrainId());
                    try (ResultSet resultSet = checkStatement.executeQuery()) {
                        resultSet.next();
                        int count = resultSet.getInt(1);
                        if (count == 0) {
                            // Insert the seat if it doesn't exist
                            insertStatement.setInt(1, seatNumber);
                            insertStatement.setInt(2, train.getTrainId());
                            insertStatement.addBatch();
                        }
                    }
                }
            }
            insertStatement.executeBatch();
            System.out.println("Seats populated successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}