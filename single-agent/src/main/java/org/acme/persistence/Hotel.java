package org.acme.persistence;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Entity
public class Hotel extends PanacheEntityBase {

    public Hotel() {
    }

    public Hotel(Integer id, String name, String location, String priceTier, LocalDate checkinDate, LocalDate checkoutDate, Integer numberOfFreeRoms) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.priceTier = priceTier;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
        this.numberOfFreeRoms = numberOfFreeRoms;
    }

    @Id
    private Integer id;

    public String name;
    public String location;
    public String priceTier;

    public LocalDate checkinDate;
    public LocalDate checkoutDate;

    public Integer numberOfFreeRoms;

    public static List<Hotel> findFlights(String location, String name) {
        if (location == null && name == null) {
            return Hotel.listAll();
        } else {

            List<String> subQueries = new ArrayList<>();
            Map<String, Object> params = new HashMap<>();

            if (location != null) {
                subQueries.add("location LIKE :location");
                params.put("location", location);
            }

            if (name != null) {
                subQueries.add("name LIKE :name");
                params.put("name", name);
            }

            subQueries.add("numberOfFreeRoms > 0");

            String query = subQueries.stream()
                    .collect(Collectors.joining(" and "));

            return Hotel.find(query, params).list();

        }
    }
}