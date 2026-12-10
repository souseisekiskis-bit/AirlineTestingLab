package airline;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AirlineServiceTest {

    private AirlineService service;
    private Predicate<Double> payment;

    @BeforeEach
    void setUp() {
        payment = mock(Predicate.class);
        when(payment.test(anyDouble())).thenReturn(true);

        List<Flight> flights = Arrays.asList(
                new Flight(1, "Москва", 15000, 5),
                new Flight(2, "Рига", 8000, 3),
                new Flight(3, "Москва", 12000, 0)
        );

        service = new AirlineService(flights, payment);
    }

    @Test
    void testSearchFlights() {
        assertEquals(2, service.searchFlights("Москва").size());
    }

    @Test
    void testSearchFlightsNotFound() {
        assertTrue(service.searchFlights("Париж").isEmpty());
    }

    @Test
    void testSearchFlightsEmptyCity() {
        assertThrows(IllegalArgumentException.class,
                () -> service.searchFlights(""));
    }

    @Test
    void testCalculatePriceWithoutDiscount() {
        assertEquals(15000, service.calculatePrice(15000, 0));
    }

    @Test
    void testCalculatePriceWithDiscount() {
        assertEquals(13000, service.calculatePrice(15000, 20));
    }

    @Test
    void testCalculatePriceInvalidDiscount() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculatePrice(15000, 150));
    }

    @Test
    void testCheckSeatsUnavailable() {
        assertFalse(service.checkSeats(3));
    }

    @Test
    void testSuccessfulBooking() {
        Booking booking = service.bookTicket(1, "Иван");
        assertNotNull(booking);
        assertEquals("Иван", booking.getPassengerName());
    }

    @Test
    void testBookingNonexistentFlight() {
        assertThrows(IllegalArgumentException.class,
                () -> service.bookTicket(99, "Иван"));
    }

    @Test
    void testBookingWithoutSeats() {
        assertThrows(IllegalStateException.class,
                () -> service.bookTicket(3, "Иван"));
    }

    @Test
    void testBookingEmptyPassengerName() {
        assertThrows(IllegalArgumentException.class,
                () -> service.bookTicket(1, ""));
    }

    @Test
    void testPaymentFailure() {
        when(payment.test(anyDouble())).thenReturn(false);

        assertNull(service.bookTicket(1, "Иван"));
        verify(payment).test(15000.0);
    }

    @Test
    void testSuccessfulCancellation() {
        Booking booking = service.bookTicket(1, "Иван");

        assertTrue(service.cancelBooking(booking.getBookingId()));
    }

    @Test
    void testCancellationNonexistentBooking() {
        assertFalse(service.cancelBooking(99));
    }

    @Test
    void testGetAllBookings() {
        service.bookTicket(1, "Иван");
        service.bookTicket(2, "Пётр");

        assertEquals(2, service.getAllBookings().size());
    }
}