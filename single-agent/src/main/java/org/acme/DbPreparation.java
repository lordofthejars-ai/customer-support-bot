package org.acme;

import io.quarkus.panache.common.Sort;
import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.acme.persistence.*;
import org.acme.rag.Ingestor;
import org.jboss.logging.Logger;

import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

@ApplicationScoped
public class DbPreparation {

    public static final String TICKET_NO = "7240005432906569";
    public static final String BOOK_REF = "C46E9F";
    public static final String PASSENGER_ID = "3442 587242";
    public static final int FLIGHT_ID = 19250;
    public static final String FLIGHT_NO = "LX0112";
    public static final String DEPARTURE_AIRPORT = "CDG";
    public static final String ARRIVAL_AIRPORT = "BSL";
    public static final String AIRCRAFT_CODE = "SU9";

    @Inject
    Ingestor ingestor;

    @Inject
    Logger logger;

    @Startup
    void startup() throws IOException {
        ingestor.ingestPolicy();
        insertData();
        updateDates();
    }

    @Transactional
    void insertData() {
        Ticket ticket = new Ticket(TICKET_NO, BOOK_REF, PASSENGER_ID);
        ticket.persist();

        Flight myFlight = new Flight(FLIGHT_ID, FLIGHT_NO, offsetDataTime("2024-04-30T12:09:03.561731-04:00"),
                offsetDataTime("2024-04-30T13:39:03.561731-04:00"), DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "On Time", AIRCRAFT_CODE, null, null);
        myFlight.persist();

        BoardingPass boardingPass = new BoardingPass(
                new BoardingPassId(TICKET_NO, FLIGHT_ID),
                28, "02A");
        boardingPass.persist();

        TicketFlight ticketFlight = new TicketFlight(
                new TicketFlightId(TICKET_NO, FLIGHT_ID), "Economy", 11000);
        ticketFlight.persist();

        List.of(
                new Flight(19227, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-20T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-20T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-20T12:13:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-20T13:43:03.561731-04:00")
                ),

                new Flight(19228, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-12T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-12T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-12T12:10:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-12T13:41:03.561731-04:00")
                ),

                new Flight(19229, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-20T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-20T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19230, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-03T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-03T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-03T12:12:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-03T13:43:03.561731-04:00")
                ),

                new Flight(19231, FLIGHT_NO,
                        OffsetDateTime.parse("2024-03-31T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-03-31T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-03-31T12:10:03.561731-04:00"),
                        OffsetDateTime.parse("2024-03-31T13:40:03.561731-04:00")
                ),

                new Flight(19232, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-04T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-04T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19233, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-01T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-01T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "On Time", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19234, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-24T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-24T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19235, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-17T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-17T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-17T12:10:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-17T13:40:03.561731-04:00")
                ),

                new Flight(19236, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-19T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-19T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-19T12:11:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-19T13:40:03.561731-04:00")
                ),

                new Flight(19237, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-26T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-26T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19238, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-08T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-08T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19239, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-09T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-09T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-09T12:17:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-09T13:47:03.561731-04:00")
                ),

                new Flight(19240, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-14T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-14T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19241, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-14T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-14T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-14T14:26:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-14T15:55:03.561731-04:00")
                ),

                new Flight(19242, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-09T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-09T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19243, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-11T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-11T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19244, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-16T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-16T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19245, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-15T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-15T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-15T12:10:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-15T13:39:03.561731-04:00")
                ),

                new Flight(19246, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-18T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-18T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19247, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-05T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-05T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-05T12:11:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-05T13:42:03.561731-04:00")
                ),

                new Flight(19248, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-23T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-23T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19249, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-13T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-13T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19251, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-07T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-07T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19252, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-06T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-06T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19253, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-25T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-25T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19254, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-19T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-19T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19255, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-22T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-22T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-22T12:10:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-22T13:41:03.561731-04:00")
                ),

                new Flight(19256, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-28T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-28T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19257, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-21T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-21T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-21T12:12:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-21T13:42:03.561731-04:00")
                ),

                new Flight(19258, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-22T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-22T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19259, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-10T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-10T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19260, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-02T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-02T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-02T12:14:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-02T13:45:03.561731-04:00")
                ),

                new Flight(19261, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-24T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-24T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-24T12:14:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-24T13:45:03.561731-04:00")
                ),

                new Flight(19262, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-16T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-16T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-16T12:12:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-16T13:43:03.561731-04:00")
                ),

                new Flight(19263, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-25T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-25T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-25T12:14:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-25T13:44:03.561731-04:00")
                ),

                new Flight(19264, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-10T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-10T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-10T12:12:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-10T13:41:03.561731-04:00")
                ),

                new Flight(19265, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-03T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-03T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19266, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-13T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-13T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-13T12:10:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-13T13:38:03.561731-04:00")
                ),

                new Flight(19267, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-15T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-15T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19268, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-28T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-28T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-28T12:13:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-28T13:41:03.561731-04:00")
                ),

                new Flight(19269, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-27T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-27T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-27T12:13:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-27T13:43:03.561731-04:00")
                ),

                new Flight(19270, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-27T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-27T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19271, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-23T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-23T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-23T12:15:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-23T13:44:03.561731-04:00")
                ),

                new Flight(19272, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-11T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-11T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-11T12:13:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-11T13:44:03.561731-04:00")
                ),

                new Flight(19273, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-08T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-08T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-08T12:14:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-08T13:46:03.561731-04:00")
                ),

                new Flight(19274, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-30T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-30T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19275, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-29T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-29T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-29T12:12:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-29T13:42:03.561731-04:00")
                ),

                new Flight(19276, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-21T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-21T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19277, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-01T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-01T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-01T12:10:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-01T13:38:03.561731-04:00")
                ),

                new Flight(19278, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-07T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-07T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-07T12:11:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-07T13:42:03.561731-04:00")
                ),

                new Flight(19279, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-18T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-18T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-18T12:14:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-18T13:44:03.561731-04:00")
                ),

                new Flight(19280, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-12T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-12T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19281, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-04T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-04T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-04T12:13:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-04T13:42:03.561731-04:00")
                ),

                new Flight(19282, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-17T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-17T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19283, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-06T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-06T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-06T12:11:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-06T13:41:03.561731-04:00")
                ),

                new Flight(19284, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-05T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-05T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19285, FLIGHT_NO,
                        OffsetDateTime.parse("2024-04-26T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-26T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Arrived", AIRCRAFT_CODE,
                        OffsetDateTime.parse("2024-04-26T15:20:03.561731-04:00"),
                        OffsetDateTime.parse("2024-04-26T16:52:03.561731-04:00")
                ),

                new Flight(19286, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-29T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-29T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                ),

                new Flight(19287, FLIGHT_NO,
                        OffsetDateTime.parse("2024-05-02T12:09:03.561731-04:00"),
                        OffsetDateTime.parse("2024-05-02T13:39:03.561731-04:00"),
                        DEPARTURE_AIRPORT, ARRIVAL_AIRPORT, "Scheduled", AIRCRAFT_CODE,
                        null, null
                )

        ).forEach(f -> f.persist());

        List.of(
                new Hotel(
                        1,
                        "Hilton Basel",
                        "Basel",
                        "Luxury",
                        LocalDate.of(2024, 4, 22),
                        LocalDate.of(2024, 4, 20),
                        10
                ),

                new Hotel(
                        2,
                        "Marriott Zurich",
                        "Zurich",
                        "Upscale",
                        LocalDate.of(2024, 4, 14),
                        LocalDate.of(2024, 4, 21),
                        10
                ),

                new Hotel(
                        3,
                        "Hyatt Regency Basel",
                        "Basel",
                        "Upper Upscale",
                        LocalDate.of(2024, 4, 2),
                        LocalDate.of(2024, 4, 20),
                        10
                ),

                new Hotel(
                        4,
                        "Radisson Blu Lucerne",
                        "Lucerne",
                        "Midscale",
                        LocalDate.of(2024, 4, 24),
                        LocalDate.of(2024, 4, 5),
                        10
                ),

                new Hotel(
                        5,
                        "Best Western Bern",
                        "Bern",
                        "Upper Midscale",
                        LocalDate.of(2024, 4, 23),
                        LocalDate.of(2024, 4, 1),
                        10
                ),

                new Hotel(
                        6,
                        "InterContinental Geneva",
                        "Geneva",
                        "Luxury",
                        LocalDate.of(2024, 4, 23),
                        LocalDate.of(2024, 4, 28),
                        10
                ),

                new Hotel(
                        7,
                        "Sheraton Zurich",
                        "Zurich",
                        "Upper Upscale",
                        LocalDate.of(2024, 4, 27),
                        LocalDate.of(2024, 4, 2),
                        10
                ),

                new Hotel(
                        8,
                        "Holiday Inn Basel",
                        "Basel",
                        "Upper Midscale",
                        LocalDate.of(2024, 4, 24),
                        LocalDate.of(2024, 4, 9),
                        10
                ),

                new Hotel(
                        9,
                        "Courtyard Zurich",
                        "Zurich",
                        "Upscale",
                        LocalDate.of(2024, 4, 3),
                        LocalDate.of(2024, 4, 13),
                        10
                ),

                new Hotel(
                        10,
                        "Comfort Inn Bern",
                        "Bern",
                        "Midscale",
                        LocalDate.of(2024, 4, 4),
                        LocalDate.of(2024, 4, 16),
                        10
                )
        ).forEach(h -> h.persist());

    }

    @Transactional
    void updateDates() {
        List<Flight> flights = Flight.listAll(Sort.descending("actualDeparture"));
        OffsetDateTime actualDeparture = flights.getFirst().actualDeparture; // Gets max date

        OffsetDateTime currentTime = OffsetDateTime.now(actualDeparture.getOffset().normalized());

        Duration timeDiff = Duration.between(actualDeparture, currentTime);

        logger.info("Updating Flights");

        for(Flight flight : flights) {
            if (flight.actualDeparture != null) {
                flight.actualDeparture = flight.actualDeparture.plus(timeDiff);
            }
            if(flight.actualArrival != null) {
                flight.actualArrival = flight.actualArrival.plus(timeDiff);
            }
            if (flight.scheduledArrival != null) {
                flight.scheduledArrival = flight.scheduledArrival.plus(timeDiff);
            }
            if (flight.scheduledDeparture != null) {
                flight.scheduledDeparture = flight.scheduledDeparture.plus(timeDiff);
            }
        }

        logger.infof("Updated %d flights", flights.size());
    }

    private OffsetDateTime offsetDataTime(String date) {
        return OffsetDateTime.parse(date);
    }

}
