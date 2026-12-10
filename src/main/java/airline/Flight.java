package airline;

public class Flight {
    private int flightId;
    private String destination;
    private double price;
    private int seats;

    public Flight(int flightId, String destination, double price, int seats) {
        this.flightId = flightId;
        this.destination = destination;
        this.price = price;
        this.seats = seats;
    }

    public int getFlightId() {
        return flightId;
    }

    public String getDestination() {
        return destination;
    }

    public double getPrice() {
        return price;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }
}