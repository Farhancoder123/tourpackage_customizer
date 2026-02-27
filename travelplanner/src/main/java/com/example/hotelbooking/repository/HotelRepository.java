package com.example.hotelbooking.repository;

import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Hotel.HotelType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByDestinationId(Long destinationId);

    List<Hotel> findByDestinationIdAndType(Long destinationId, HotelType type);

    List<Hotel> findByDestinationIdOrderByRatingDesc(Long destinationId);

    List<Hotel> findByDestinationIdAndPricePerNightLessThanEqualOrderByRatingDesc(Long destinationId, Double maxPrice);
}
