package org.acme.persistence;

import io.quarkus.test.junit.QuarkusTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@QuarkusTest
public class TicketTest {

    @Test
    public void shouldFetchUserFlightInfo() {
        PassengerFlightInfo userFlightInformation = Ticket.findUserFlightInformation("3442 587242");

        assertThat(userFlightInformation).isNotNull();
        assertThat(userFlightInformation.bookingRef()).isEqualTo("C46E9F");
        assertThat(userFlightInformation.flightId()).isEqualTo(19250);
    }

}
