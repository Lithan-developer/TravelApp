package com.travelease.controller;
import com.travelease.model.TravelPackage;import com.travelease.repository.TravelPackageRepository;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/packages")
public class PackageController {
 private final TravelPackageRepository repo;public PackageController(TravelPackageRepository r){repo=r;}
 @GetMapping public List<TravelPackage> all(){return repo.findAll().stream().filter(TravelPackage::isActive).toList();}
 @GetMapping("/{id}") public TravelPackage one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
}
