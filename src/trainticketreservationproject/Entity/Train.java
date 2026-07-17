// Train.java
package trainticketreservationproject.Entity;

import java.util.Date;

public class Train {
    private int trainId;
    private String trainName;
    private Date departureDate;
    private String destination;
    private int totalSeats;
    private double price;

    public Train(int trainId, String trainName, Date departureDate, String destination, int totalSeats, double price) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.departureDate = departureDate;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.price = price;
    }

    public int getTrainId() {
        return trainId;
    }

    public String getTrainName() {
        return trainName;
    }


    public String getDestination() {
        return destination;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public double getPrice() {
        return price;
    }
}
