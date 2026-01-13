package org.acme.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TicketFlightId implements Serializable {

    public TicketFlightId() {
    }

    public TicketFlightId(String ticketNo, Integer flightId) {
        this.ticketNo = ticketNo;
        this.flightId = flightId;
    }

    @Column(name = "ticket_no")
    public String ticketNo;
    @Column(name = "flight_id")
    public Integer flightId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TicketFlightId that = (TicketFlightId) o;
        return Objects.equals(ticketNo, that.ticketNo) && Objects.equals(flightId, that.flightId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticketNo, flightId);
    }
}
