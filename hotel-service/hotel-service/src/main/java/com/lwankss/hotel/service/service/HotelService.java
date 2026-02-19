package com.lwankss.hotel.service.service;

import com.lwankss.hotel.service.entities.Hotel;

import java.util.List;

public interface HotelService {
    List<Hotel> getAllHotels();

    Hotel getHotelById(String id);

    Hotel saveHotel(Hotel hotel);

    Hotel updateHotel(Hotel hotel);

    void deleteHotel(String id);
}
