package com.his.hisbackend.controller;

import com.his.hisbackend.model.Admission;
import com.his.hisbackend.service.AdmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class AdmissionController {
    
    private final AdmissionService admissionService;
    
    public AdmissionController(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }
    
    @PostMapping("/public/admissions")
    public ResponseEntity<Admission> createApplication(@RequestBody Admission admission) {
        return ResponseEntity.ok(admissionService.createApplication(admission));
    }
    
    @GetMapping("/admin/admissions")
    public ResponseEntity<List<Admission>> getAllApplications() {
        return ResponseEntity.ok(admissionService.getAllApplications());
    }
    
    @GetMapping("/admin/admissions/pending")
    public ResponseEntity<List<Admission>> getPendingApplications() {
        return ResponseEntity.ok(admissionService.getPendingApplications());
    }
    
    @GetMapping("/admin/admissions/unreviewed")
    public ResponseEntity<List<Admission>> getUnreviewedApplications() {
        return ResponseEntity.ok(admissionService.getUnreviewedApplications());
    }
    
    @GetMapping("/admin/admissions/{id}")
    public ResponseEntity<Admission> getApplicationById(@PathVariable Long id) {
        Admission admission = admissionService.getApplicationById(id);
        return admission != null ? ResponseEntity.ok(admission) : ResponseEntity.notFound().build();
    }
    
    @PutMapping("/admin/admissions/{id}/status")
    public ResponseEntity<Admission> updateApplicationStatus(
            @PathVariable Long id,
            @RequestBody String status) {
        Admission admission = admissionService.updateApplicationStatus(id, status);
        return admission != null ? ResponseEntity.ok(admission) : ResponseEntity.notFound().build();
    }
    
    @PutMapping("/admin/admissions/{id}/reviewed")
    public ResponseEntity<Admission> markAsReviewed(@PathVariable Long id) {
        Admission admission = admissionService.markAsReviewed(id);
        return admission != null ? ResponseEntity.ok(admission) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/admissions/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        admissionService.deleteApplication(id);
        return ResponseEntity.ok().build();
    }
}
