package com.travelease.controller;
import com.travelease.model.ContactInquiry;import com.travelease.repository.ContactInquiryRepository;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/contact")
public class ContactController {
 private final ContactInquiryRepository repo;public ContactController(ContactInquiryRepository r){repo=r;}
 @PostMapping public ContactInquiry submit(@RequestBody ContactInquiry c){c.setStatus("NEW");return repo.save(c);}
}
