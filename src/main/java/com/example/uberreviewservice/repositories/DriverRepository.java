package com.example.uberreviewservice.repositories;

import com.example.vahakentityservice.models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver, Long> {
//
    Optional<Driver> findByIdAndLicenseNumber(Long id, String licenseNumber);

    Optional<Driver> findByLicenseNumber(String licenseNumber);

//    @Query(nativeQuery = true, value = "SELECT * FROM Driver WHERE id = :id AND license_number = :licenseNumber")
//    Optional<Driver> rawFindByIdAndLicenseNumber(Long id, String licenseNumber);
//
//    @Query("SELECT * from Driver where id = :id AND license_number = :licenseNumber")
//    Optional<Driver> rawFindByIdAndName(Long id, String name);
}
