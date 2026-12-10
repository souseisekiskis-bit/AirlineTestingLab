package airline;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class AirlineService {
    private static final Logger logger = LogManager.getLogger(AirlineService.class);

    private final List<Flight> flights;
    private final List<Booking> bookings = new ArrayList<>();
    private final Predicate<Double> paymentFunction;
    private int nextBookingId = 1;

    public AirlineService(List<Flight> flights, Predicate<Double> paymentFunction) {
        this.flights = flights;
        this.paymentFunction = paymentFunction;
    }

    public List<Flight> searchFlights(String destination) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Город не может быть пустым");
        }

        List<Flight> result = new ArrayList<>();

        for (Flight flight : flights) {
            if (flight.getDestination().equalsIgnoreCase(destination)) {
                result.add(flight);
            }
        }

        logger.info("Выполнен поиск рейсов: {}", destination);
        return result;
    }

    public double calculatePrice(double price, double discount) {
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Недопустимая скидка");
        }

        return price - price * discount / 100;
    }

    public boolean checkSeats(int flightId) {
        Flight flight = findFlight(flightId);
        return flight != null && flight.getSeats() > 0;
    }

    public Booking bookTicket(int flightId, String passengerName) {
        if (passengerName == null || passengerName.isBlank()) {
            throw new IllegalArgumentException("Имя пассажира не может быть пустым");
        }

        Flight flight = findFlight(flightId);

        if (flight == null) {
            throw new IllegalArgumentException("Рейс не найден");
        }

        if (flight.getSeats() <= 0) {
            throw new IllegalStateException("Нет свободных мест");
        }

        if (!paymentFunction.test(flight.getPrice())) {
            logger.warn("Оплата не прошла");
            return null;
        }

        flight.setSeats(flight.getSeats() - 1);

        Booking booking = new Booking(
                nextBookingId++,
                passengerName,
                flightId,
                flight.getPrice()
        );

        bookings.add(booking);
        logger.info("Создано бронирование: {}", booking.getBookingId());

        return booking;
    }

    public boolean cancelBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                bookings.remove(booking);
                logger.info("Отменено бронирование: {}", bookingId);
                return true;
            }
        }

        return false;
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }

    private Flight findFlight(int flightId) {
        for (Flight flight : flights) {
            if (flight.getFlightId() == flightId) {
                return flight;
            }
        }

        return null;
    }
}