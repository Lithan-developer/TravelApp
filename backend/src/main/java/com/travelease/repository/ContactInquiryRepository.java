package com.travelease.repository;
import com.travelease.model.ContactInquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ContactInquiryRepository extends JpaRepository<ContactInquiry,Long> {  }
