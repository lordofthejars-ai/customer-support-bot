package org.acme.persistence;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.time.OffsetDateTime;

@RegisterForReflection
public record PassengerFlightInfo(
        String ticketNo,
        String bookingRef,
        Integer flightId,
        String flightNo,
        String departureAirport,
        String arrivalAirport,
        OffsetDateTime scheduledDeparture,
        OffsetDateTime scheduledArrival,
        String seatNo,
        String fareConditions
) {}
