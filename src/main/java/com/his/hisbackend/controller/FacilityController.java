package com.his.hisbackend.controller;

import com.his.hisbackend.model.Facility;
import com.his.hisbackend.service.FacilityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class FacilityController {
    
    private final FacilityService facilityService;
    
    public FacilityController(FacilityService facilityService) {
        this.facilityService = facilityService;
    }
    
    @GetMapping("/public/facilities")
    public ResponseEntity<List<Facility>> getActiveFacilities() {
        return ResponseEntity.ok(facilityService.getActiveFacilities());
    }
    
    @GetMapping("/admin/facilities")
    public ResponseEntity<List<Facility>> getAllFacilities() {
        return ResponseEntity.ok(facilityService.getAllFacilities());
    }
    
    @GetMapping("/admin/facilities/{id}")
    public ResponseEntity<Facility> getFacilityById(@PathVariable Long id) {
        Facility facility = facilityService.getFacilityById(id);
        return facility != null ? ResponseEntity.ok(facility) : ResponseEntity.notFound().build();
    }
    
    @PostMapping("/admin/facilities")
    public ResponseEntity<Facility> createFacility(@RequestBody Facility facility) {
        return ResponseEntity.ok(facilityService.createFacility(facility));
    }
    
    @PutMapping("/admin/facilities/{id}")
    public ResponseEntity<Facility> updateFacility(@PathVariable Long id, @RequestBody Facility facility) {
        Facility updated = facilityService.updateFacility(id, facility);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/facilities/{id}")
    public ResponseEntity<Void> deleteFacility(@PathVariable Long id) {
        facilityService.deleteFacility(id);
        return ResponseEntity.ok().build();
    }
}
