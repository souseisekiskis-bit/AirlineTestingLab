package airline;

public class Booking {
    private int bookingId;
    private String passengerName;
    private int flightId;
    private double price;

    public Booking(int bookingId, String passengerName, int flightId, double price) {
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.flightId = flightId;
        this.price = price;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getFlightId() {
        return flightId;
    }

    public double getPrice() {
        return price;
    }
}