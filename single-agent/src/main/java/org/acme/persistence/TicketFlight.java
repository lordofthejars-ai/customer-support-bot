package org.acme.persistence;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class TicketFlight extends PanacheEntityBase {

    public TicketFlight() {
    }

    public TicketFlight(TicketFlightId id, String fareConditions, Integer amount) {
        this.id = id;
        this.fareConditions = fareConditions;
        this.amount = amount;
    }

    @EmbeddedId
    public TicketFlightId id;

    public String fareConditions;
    public Integer amount;
}
