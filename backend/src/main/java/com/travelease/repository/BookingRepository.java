package com.travelease.repository;
import com.travelease.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface BookingRepository extends JpaRepository<Booking,Long> { List<Booking> findByUserEmailOrderByCreatedAtDesc(String email); }
