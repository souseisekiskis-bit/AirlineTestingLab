
package airline;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) throws Exception {
        List<Flight> flights = Arrays.asList(
                new Flight(1, "Москва", 15000, 5),
                new Flight(2, "Рига", 8000, 3)
        );

        AirlineService service = new AirlineService(flights, amount -> true);

        service.bookTicket(1, "Иван");

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(service.getAllBookings());

        logger.info("Приложение запущено");
        System.out.println("Бронирования в формате JSON:");
        System.out.println(json);
    }
}
