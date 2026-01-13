package org.acme.persistence;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Entity
public class Flight extends PanacheEntityBase {

    public Flight() {
    }

    public Flight(Integer flightId, String flightNo, OffsetDateTime scheduledDeparture, OffsetDateTime scheduledArrival, String departureAirport, String arrivalAirport, String status, String aircraftCode, OffsetDateTime actualDeparture, OffsetDateTime actualArrival) {
        this.flightId = flightId;
        this.flightNo = flightNo;
        this.scheduledDeparture = scheduledDeparture;
        this.scheduledArrival = scheduledArrival;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.status = status;
        this.aircraftCode = aircraftCode;
        this.actualDeparture = actualDeparture;
        this.actualArrival = actualArrival;
    }

    @Id
    public Integer flightId;

    public String flightNo;
    public OffsetDateTime scheduledDeparture;
    public OffsetDateTime scheduledArrival;

    public String departureAirport;
    public String arrivalAirport;

    public String status;
    public String aircraftCode;

    public OffsetDateTime actualDeparture;
    public OffsetDateTime actualArrival;

    public static List<Flight> findFlights(String departureAirport, String arrivalAirport, OffsetDateTime startTime, OffsetDateTime endTime) {
        if (departureAirport == null && arrivalAirport == null && startTime == null && endTime == null) {
            return Flight.listAll();
        } else {

            List<String> subQueries = new ArrayList<>();
            Map<String, Object> params = new HashMap<>();
            if (departureAirport != null) {
                subQueries.add("departureAirport = :departureAirport");
                params.put("departureAirport", departureAirport);
            }
            if(arrivalAirport != null) {
                subQueries.add("arrivalAirport = :arrivalAirport");
                params.put("arrivalAirport", arrivalAirport);
            }
            if (startTime != null) {
                subQueries.add("scheduledDeparture >= :scheduledDeparture");
                params.put("scheduledDeparture", startTime);
            }
            if (endTime != null) {
                subQueries.add("scheduledDeparture <= :scheduledDeparture");
                params.put("scheduledDeparture", endTime);
            }
            String query = subQueries.stream()
                    .collect( Collectors.joining(" and ") );

            return Flight.find(query, params).list();
        }
    }
}
