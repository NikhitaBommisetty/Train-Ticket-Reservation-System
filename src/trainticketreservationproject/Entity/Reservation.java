// Reservation.java
package trainticketreservationproject.Entity;

import java.util.List;

public class Reservation {
    private int reservationId;
    private User user;
    private Train train;
    private List<Seat> seats;

    public Reservation(int reservationId, User user, Train train, List<Seat> seats) {
        this.reservationId = reservationId;
        this.user = user;
        this.train = train;
        this.seats = seats;
    }

    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public User getUser() {
        return user;
    }


    public Train getTrain() {
        return train;
    }

}
