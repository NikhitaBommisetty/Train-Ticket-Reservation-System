package trainticketreservationproject.Service;

import trainticketreservationproject.DAO.BookingDAO;
import trainticketreservationproject.DAO.SeatDAO;
import trainticketreservationproject.Entity.Reservation;
import trainticketreservationproject.Entity.Seat;
import trainticketreservationproject.Entity.Train;
import trainticketreservationproject.Entity.User;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class BookingManager {
    private final BookingDAO bookingDAO;

    private final SeatDAO seatDAO;
    public BookingManager(DatabaseManager databaseManager) {
        this.bookingDAO = new BookingDAO(databaseManager);
        this.seatDAO = new SeatDAO(databaseManager);
    }

    public List<Train> searchTrains(Date departureDate, String destination) {
        try {
            return bookingDAO.getTrainsByDestinationAndDate(departureDate, destination);
        } catch (SQLException e) {
            System.err.println("Error searching trains: " + e.getMessage());
            return null;
        }
    }

    public boolean makeReservation(User user, Train train, List<Seat> seats) {
        try {
            // Check availability
            int availableSeats = seatDAO.getAvailableSeatsCount(train.getTrainId());
            if (availableSeats < seats.size()) {
                System.out.println("Not enough seats available.");
                return false;
            }

            // Book seats and insert reservation
            seatDAO.bookSeats(train.getTrainId(), seats);
            Reservation reservation = new Reservation(0, user, train, seats);
            bookingDAO.insertReservation(reservation);
            seatDAO.insertBookedSeats(reservation.getReservationId(), train.getTrainId(), seats);
            System.out.println("Reservation successful.");
            return true;
        } catch (SQLException e) {
            System.err.println("Error making reservation: " + e.getMessage());
            return false;
        }
    }
}
