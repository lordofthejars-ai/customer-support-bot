package org.acme.persistence;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@QuarkusTest
public class FlightTest {

    @Test
    public void shouldFindFlights() {

        List<Flight> flights = Flight.findFlights("CDG", "BSL", null, null);
        assertThat(flights).hasSize(61);

    }

    @Test
    public void shouldFindFlightsByDate() {
        OffsetDateTime offsetDateTime = OffsetDateTime.parse("2025-12-29T11:43:50.876816-04:00");

        List<Flight> flights = Flight.findFlights("CDG", "BSL", offsetDateTime, null);
        assertThat(flights).hasSize(31);

    }

}
