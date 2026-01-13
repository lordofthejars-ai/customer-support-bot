package org.acme.ai;


import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.hotel.HotelController;
import org.acme.persistence.Hotel;
import org.jboss.logging.Logger;

import java.util.List;

@ApplicationScoped
public class HotelTools {

    @Inject
    HotelController hotelController;

    @Inject
    Logger logger;

    @Tool("Search for hotels based on location, name")
    List<Hotel> searchHotels(
            @P(value = "Location of the hotel", required = false) String location,
            @P(value = "Name of the hotel", required = false) String name) {

        logger.infof("> searchHotels: Location: %s Name: %s", location, name);
        try {
            return hotelController.searchHotel(location, name);
        } catch (Throwable t) {
            logger.errorf(t, "Error searching hotels");
            throw t;
        }

    }

    @Tool("Book a hotel by its ID")
    String bookHotel(@P("Hotel ID") Integer id) {
        logger.infof("> bookHotel: Id: %s", id);
        try {
            Hotel bookedHotel = hotelController.bookHotel(id);
            return "Hotel %s successfully booked.".formatted(id);
        } catch (Throwable t) {
            logger.errorf(t, "Error booking hotels");
            return t.getMessage();
        }
    }

    @Tool("Cancel a hotel by its ID ")
    String cancelHotel(@P("Hotel ID") Integer id) {
        logger.infof("> cancelHotel: Id: %s", id);
        try {
            hotelController.cancelHotel(id);
            return "Hotel %s successfully cancelled.".formatted(id);
        } catch (Throwable t) {
            logger.errorf(t, "Error cancel hotels");
            return t.getMessage();
        }
    }

}
