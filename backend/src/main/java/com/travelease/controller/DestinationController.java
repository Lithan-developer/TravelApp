package com.travelease.controller;
import com.travelease.model.Destination;import com.travelease.repository.DestinationRepository;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/destinations")
public class DestinationController {
 private final DestinationRepository repo;public DestinationController(DestinationRepository r){repo=r;}
 @GetMapping public List<Destination> all(){return repo.findAll();}
}
