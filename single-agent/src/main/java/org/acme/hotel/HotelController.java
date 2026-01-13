package org.acme.hotel;


import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;
import org.acme.flight.RebookException;
import org.acme.persistence.Hotel;

import java.util.List;

@Singleton
public class HotelController {


    @Transactional
    public List<Hotel> searchHotel(String location, String name) {
        return Hotel.findFlights(location, name);
    }

    @Transactional
    public Hotel bookHotel(Integer id) throws BookException {

        Hotel hotel = Hotel.findById(id);

        if (hotel == null) {
            throw new BookException("Invalid new Hotel ID provided.");
        }

        if (hotel.numberOfFreeRoms < 1) {
            throw new BookException("No more free rooms");
        }

        hotel.numberOfFreeRoms--;

        return hotel;

    }

    @Transactional
    public void cancelHotel(Integer id) throws CancelException {
        Hotel hotel = Hotel.findById(id);

        if (hotel == null) {
            throw new CancelException("Invalid new Hotel ID provided.");
        }

        hotel.numberOfFreeRoms++;

    }

}
