package trainticketreservationproject.DAO;

import trainticketreservationproject.Entity.Seat;
import trainticketreservationproject.Entity.Train;
import trainticketreservationproject.Service.DatabaseManager;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {

    private final DatabaseManager databaseManager;

    public SeatDAO(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    public void bookSeats(int trainId, List<Seat> seats) throws SQLException {
        String sql = "UPDATE Seat SET isBooked = TRUE WHERE seatNumber = ? AND trainId = ?";
        try (PreparedStatement statement = databaseManager.getConnection().prepareStatement(sql)) {
            for (Seat seat : seats) {
                statement.setInt(1, seat.getSeatNumber());
                statement.setInt(2, trainId);
                statement.addBatch();
            }
            statement.executeBatch();
        }
    }

    public void insertBookedSeats(int reservationId, int trainId, List<Seat> seats) throws SQLException {
        String sql = "INSERT INTO BookedSeat (reservationId, seatNumber, trainId) VALUES (?, ?, ?)";
        try (PreparedStatement statement = databaseManager.getConnection().prepareStatement(sql)) {
            for (Seat seat : seats) {
                statement.setInt(1, reservationId);
                statement.setInt(2, seat.getSeatNumber());
                statement.setInt(3, trainId);
                statement.addBatch();
            }
            statement.executeBatch();
        }
    }

    public int getAvailableSeatsCount(int trainId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Seat WHERE trainId = ? AND isBooked = FALSE";
        try (PreparedStatement statement = databaseManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, trainId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }
        }
        return 0;
    }

    public List<Seat> getAvailableSeats(int trainId) throws SQLException {
        String sql = "SELECT seatNumber, isBooked FROM Seat WHERE trainId = ? AND isBooked = FALSE";
        try (PreparedStatement statement = databaseManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, trainId);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Seat> availableSeats = new ArrayList<>();
                while (resultSet.next()) {
                    Seat seat = new Seat(resultSet.getInt("seatNumber"), resultSet.getBoolean("isBooked"));
                    availableSeats.add(seat);
                }
                return availableSeats;
            }
        }
    }
}


