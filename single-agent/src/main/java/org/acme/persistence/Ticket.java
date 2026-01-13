package org.acme.persistence;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@Entity
@NamedQueries({
        @NamedQuery(name = "Ticket.user_flight_information", query = """
                SELECT
                            t.ticketNo,
                            t.bookRef,
                            f.flightId,
                            f.flightNo,
                            f.departureAirport,
                            f.arrivalAirport,
                            f.scheduledDeparture,
                            f.scheduledArrival,
                            bp.seatNo,
                            tf.fareConditions
                        FROM Ticket t
                        JOIN TicketFlight tf 
                            ON t.ticketNo = tf.id.ticketNo
                        JOIN Flight f
                            ON tf.id.flightId = f.flightId
                        JOIN BoardingPass bp
                            ON bp.id.ticketNo = t.ticketNo
                           AND bp.id.flightId = f.flightId
                        WHERE t.passengerId = ?1
                """)
})
public class Ticket extends PanacheEntityBase {

    public Ticket() {
    }

    public Ticket(String ticketNo, String bookRef, String passengerId) {
        this.ticketNo = ticketNo;
        this.bookRef = bookRef;
        this.passengerId = passengerId;
    }

    @Id
    public String ticketNo;

    public String bookRef;
    public String passengerId;

    public static PassengerFlightInfo findUserFlightInformation(String passengerId) {
        PanacheQuery<PassengerFlightInfo> flightInfoPanacheQuery = find("#Ticket.user_flight_information", passengerId)
                .project(PassengerFlightInfo.class);
        return flightInfoPanacheQuery.firstResult();
    }

}
