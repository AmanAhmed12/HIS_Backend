package com.his.hisbackend.service;

import com.his.hisbackend.model.Admission;
import com.his.hisbackend.repository.AdmissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdmissionService {
    
    private final AdmissionRepository admissionRepository;
    private final EmailService emailService;
    
    public AdmissionService(AdmissionRepository admissionRepository, EmailService emailService) {
        this.admissionRepository = admissionRepository;
        this.emailService = emailService;
    }
    
    public List<Admission> getAllApplications() {
        return admissionRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public List<Admission> getPendingApplications() {
        return admissionRepository.findByApplicationStatusOrderByCreatedAtDesc("PENDING");
    }
    
    public List<Admission> getUnreviewedApplications() {
        return admissionRepository.findByIsReviewedFalseOrderByCreatedAtDesc();
    }
    
    public Admission getApplicationById(Long id) {
        return admissionRepository.findById(id).orElse(null);
    }
    
    public Admission createApplication(Admission admission) {
        return admissionRepository.save(admission);
    }
    
    public Admission updateApplicationStatus(Long id, String status) {
        Admission admission = admissionRepository.findById(id).orElse(null);
        if (admission != null) {
            String previousStatus = admission.getApplicationStatus();
            admission.setApplicationStatus(status);
            Admission updatedAdmission = admissionRepository.save(admission);
            
            // Send email when status changes to APPROVED
            if ("APPROVED".equals(status) && !"APPROVED".equals(previousStatus)) {
                try {
                    emailService.sendApprovalEmail(
                        admission.getParentName(),
                        admission.getStudentName(),
                        admission.getEmail()
                    );
                } catch (Exception e) {
                    System.err.println("Failed to send approval email: " + e.getMessage());
                }
            }
            
            return updatedAdmission;
        }
        return null;
    }
    
    public Admission markAsReviewed(Long id) {
        Admission admission = admissionRepository.findById(id).orElse(null);
        if (admission != null) {
            admission.setIsReviewed(true);
            return admissionRepository.save(admission);
        }
        return null;
    }
    
    public void deleteApplication(Long id) {
        admissionRepository.deleteById(id);
    }
}
