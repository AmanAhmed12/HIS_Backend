package com.his.hisbackend.controller;

import com.his.hisbackend.model.Facility;
import com.his.hisbackend.service.CloudinaryService;
import com.his.hisbackend.service.FacilityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class FacilityController {
    
    private final FacilityService facilityService;
    private final CloudinaryService cloudinaryService;
    
    public FacilityController(FacilityService facilityService, CloudinaryService cloudinaryService) {
        this.facilityService = facilityService;
        this.cloudinaryService = cloudinaryService;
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
    
    @PostMapping("/admin/facilities/upload")
    public ResponseEntity<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String imageUrl = cloudinaryService.uploadImage(file);
            return ResponseEntity.ok(Map.of("url", imageUrl));
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Failed to upload image"));
        }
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
