package com.example.hotelbooking.controller;

import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Hotel.HotelType;
import com.example.hotelbooking.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "*")
public class HotelController {

    private final HotelRepository hotelRepository;

    @Autowired
    public HotelController(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @GetMapping
    public List<Hotel> getHotels(
            @RequestParam Long destinationId,
            @RequestParam(required = false) String type) {

        if (type != null && !type.isBlank()) {
            HotelType hotelType = HotelType.valueOf(type.toUpperCase());
            return hotelRepository.findByDestinationIdAndType(destinationId, hotelType);
        }
        return hotelRepository.findByDestinationIdOrderByRatingDesc(destinationId);
    }

    @GetMapping("/{id}")
    public Hotel getHotel(@PathVariable Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
    }
}
