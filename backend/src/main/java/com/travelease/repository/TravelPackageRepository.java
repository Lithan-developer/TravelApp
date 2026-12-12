package com.travelease.repository;
import com.travelease.model.TravelPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface TravelPackageRepository extends JpaRepository<TravelPackage,Long> {  }
