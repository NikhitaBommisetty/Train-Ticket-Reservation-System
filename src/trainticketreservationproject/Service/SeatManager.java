package trainticketreservationproject.Service;


import trainticketreservationproject.DAO.SeatDAO;
import trainticketreservationproject.Entity.Seat;

import java.sql.SQLException;
import java.util.List;

public class SeatManager {

    private final SeatDAO seatDAO;

    public SeatManager(DatabaseManager databaseManager) {
        this.seatDAO = new SeatDAO(databaseManager);
    }

    public List<Seat> getAvailableSeats(int trainId) {
        try {
            return seatDAO.getAvailableSeats(trainId);
        } catch (SQLException e) {
            System.err.println("Error retrieving available seats: " + e.getMessage());
            return null;
        }
    }
}
