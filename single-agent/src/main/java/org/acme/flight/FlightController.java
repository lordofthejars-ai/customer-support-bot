package org.acme.flight;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;
import org.acme.persistence.Flight;
import org.acme.persistence.PassengerFlightInfo;
import org.acme.persistence.Ticket;
import org.acme.persistence.TicketFlight;

import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Singleton
public class FlightController {

    @Transactional
    public PassengerFlightInfo fetchUserFlightInformation(String passengerId) {
        return Ticket.findUserFlightInformation(passengerId);
    }

    @Transactional
    public List<Flight> searchFlights(String departureAirport, String arrivalAirport, OffsetDateTime startTime, OffsetDateTime endTime) {
        return Flight.findFlights(departureAirport, arrivalAirport, startTime, endTime);
    }

    @Transactional
    public void updateTicketToNewFlight(Integer newFlightId, String ticketNumber, String passengerId) throws RebookException {

        Flight newFlight = Flight.findById(newFlightId);

        if (newFlight == null) {
            throw new RebookException("Invalid new flight ID provided.");
        }

        OffsetDateTime newScheduledDeparture = newFlight.scheduledDeparture;
        OffsetDateTime currentTime = OffsetDateTime.now(newScheduledDeparture.getOffset().normalized());

        Duration timeDiff = Duration.between(currentTime, newScheduledDeparture);

        if (timeDiff.toHours() < 3) {
            throw new RebookException("Not permitted to reschedule to a flight that is less than 3 hours from the current time. Selected flight is at %s.".formatted(newScheduledDeparture));
        }

        TicketFlight currentFlight = TicketFlight.find("id.ticketNo", ticketNumber).firstResult();

        if (currentFlight == null) {
            throw new RebookException("No existing ticket found for the given ticket number.");
        }

        Ticket currentTicket = Ticket.find("ticketNo = ?1 and passengerId = ?2", ticketNumber, passengerId).firstResult();

        if (currentTicket == null) {
            throw new RebookException("Current signed-in passenger with ID %s not the owner of ticket %s".formatted(passengerId, ticketNumber));
        }

        TicketFlight.update("id.flightId = ?1 WHERE id.ticketNo = ?2", newFlightId, ticketNumber);

    }

    @Transactional
    public void cancelTicket(String ticketNumber, String passengerId) throws CancelException {
        TicketFlight currentFlight = TicketFlight.find("id.ticketNo", ticketNumber).firstResult();

        if (currentFlight == null) {
            throw new CancelException("No existing ticket found for the given ticket number.");
        }

        Ticket currentTicket = Ticket.find("ticketNo = ?1 and passengerId = ?2", ticketNumber, passengerId).firstResult();

        if (currentTicket == null) {
            throw new CancelException("Current signed-in passenger with ID %s not the owner of ticket %s".formatted(passengerId, ticketNumber));
        }

        TicketFlight.delete("id.ticketNo = ?1", ticketNumber);

    }


}
