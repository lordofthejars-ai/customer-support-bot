package org.acme.flight;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Sort;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.acme.persistence.Flight;
import org.acme.persistence.TicketFlight;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@QuarkusTest
public class FlightControllerTest {

    @Inject
    FlightController flightController;

    @Test
    public void shouldNotRescheduleToFlightLessThan3Hours() {

        assertThatThrownBy(
                () -> flightController
                        .updateTicketToNewFlight(19275,
                                "7240005432906569", "3442 587242")
        ).isInstanceOf(RebookException.class).hasMessageContaining("Not permitted to reschedule to a flight that is less than 3 hours from the current time.");
    }

    @Test
    public void shouldRescheduleAFlight() throws RebookException {
        flightController.updateTicketToNewFlight(19238, "7240005432906569", "3442 587242");

        TicketFlight tf = TicketFlight.find("id.ticketNo = ?1 and id.flightId = ?2", "7240005432906569", 19238).firstResult();
        assertThat(tf).isNotNull();

    }

}
