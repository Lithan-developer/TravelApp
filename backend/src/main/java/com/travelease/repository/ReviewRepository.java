package com.travelease.repository;
import com.travelease.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ReviewRepository extends JpaRepository<Review,Long> { List<Review> findByApprovedTrueOrderByCreatedAtDesc(); }
