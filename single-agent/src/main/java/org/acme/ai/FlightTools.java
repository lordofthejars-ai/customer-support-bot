package org.acme.ai;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.flight.CancelException;
import org.acme.flight.FlightController;
import org.acme.flight.RebookException;
import org.acme.persistence.Flight;
import org.acme.persistence.PassengerFlightInfo;
import org.jboss.logging.Logger;

import java.time.OffsetDateTime;
import java.util.List;

@ApplicationScoped
public class FlightTools {

    @Inject
    FlightController flightController;

    @Inject
    Logger logger;

    @Tool("Fetch all tickets for the user along with corresponding flight information and seat assignments")
    PassengerFlightInfo fetchUserFlightInformation(@P("The passenger identification to find the flight") String passengerId) {

        logger.infof("> fetchUserFlightInformation: Passenger Id: %s", passengerId);

        try {
            return flightController.fetchUserFlightInformation(passengerId);
        } catch (Throwable t) {
            logger.errorf(t, "Error fetching user flight information");
            throw t;
        }
    }

    @Tool("Search flights information for the given parameters")
    List<Flight> searchFlights(@P(value = "departure airport code", required = false) String departureAirport,
                               @P(value = "arrival airport code", required = false)String arrivalAirport,
                               @P(value = "Initial departure time range in ISO-8601 format", required = false) String startTime,
                               @P(value = "End departure time range in ISO-8601 format", required = false) String endTime) {

        logger.infof("> searchFlights: Departure: %s Arrival: %s Start: %s End: %s", departureAirport, arrivalAirport, startTime, endTime);

        try {
            return flightController.searchFlights(departureAirport, arrivalAirport, parse(startTime), parse(endTime));
        } catch (Throwable t) {
            logger.errorf(t, "Error fetching user flight information");
            throw t;
        }
    }

    private OffsetDateTime parse(String time) {
        if (time != null) {
            OffsetDateTime.parse(time);
        }
        return null;
    }

    @Tool("Update the user's ticket to a new valid flight.")
    String updateTicketToNewFlight(
            @P("Id of the new flight") Integer newFlightId,
            @P("Ticket number to update") String ticketNumber,
            @P("The passenger identification to find the flight") String passengerId) throws RebookException {

        logger.infof("> updateTicketToNewFlight: New Flight Id: %s Ticket Number: %s Passenger Id: %s", newFlightId, ticketNumber, passengerId);

        try {
            flightController.updateTicketToNewFlight(newFlightId, ticketNumber, passengerId);
        } catch (Throwable t) {
            logger.errorf(t, "Error fetching user flight information");
            throw t;
        }

        return "Ticket successfully updated to new flight.";
    }

    @Tool("Cancel the user's ticket and remove it from the database.")
    String cancelTicket(
            @P("Ticket number to cancel") String ticketNumber,
            @P("The passenger identification to find the flight") String passengerId) throws CancelException {

        logger.infof("> cancelTicket: Ticket Number: %s Passenger Id: %s", ticketNumber, passengerId);

        try {
            flightController.cancelTicket(ticketNumber, passengerId);
        } catch (Throwable t) {
            logger.errorf(t, "Error fetching user flight information");
            throw t;
        }
        return "Ticket successfully cancelled.";

    }

}
