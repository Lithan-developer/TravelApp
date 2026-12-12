package com.travelease.repository;
import com.travelease.model.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface DestinationRepository extends JpaRepository<Destination,Long> {  }
