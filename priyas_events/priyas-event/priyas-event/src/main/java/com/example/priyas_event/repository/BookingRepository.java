package com.example.priyas_event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.priyas_event.entity.Booking;

// JpaRepository<EntityClass, IdDataType>
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Spring Data JPA provides all necessary methods (save, findAll, findById, etc.)
}

