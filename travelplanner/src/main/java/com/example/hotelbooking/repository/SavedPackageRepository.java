package com.example.hotelbooking.repository;

import com.example.hotelbooking.model.SavedPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SavedPackageRepository extends JpaRepository<SavedPackage, Long> {
}
