package org.acme.hotel;


import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.acme.persistence.Hotel;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@QuarkusTest
public class HotelControllerTest {

    @Inject
    HotelController hotelController;

    @Test
    public void shouldFindHotels() {
        List<Hotel> basel = hotelController.searchHotel("Basel", null);
        assertThat(basel).hasSize(3);
    }

}
