package com.example.hotelbooking.repository;

import com.example.hotelbooking.model.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TourPackageRepository extends JpaRepository<TourPackage, Long> {
    List<TourPackage> findByStatusOrderByIdDesc(String status);
}
