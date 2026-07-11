package com.his.hisbackend.service;

import com.his.hisbackend.model.Facility;
import com.his.hisbackend.repository.FacilityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacilityService {
    
    private final FacilityRepository facilityRepository;
    
    public FacilityService(FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }
    
    public List<Facility> getAllFacilities() {
        return facilityRepository.findAll();
    }
    
    public List<Facility> getActiveFacilities() {
        return facilityRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
    }
    
    public Facility getFacilityById(Long id) {
        return facilityRepository.findById(id).orElse(null);
    }
    
    public Facility createFacility(Facility facility) {
        return facilityRepository.save(facility);
    }
    
    public Facility updateFacility(Long id, Facility facilityDetails) {
        Facility facility = facilityRepository.findById(id).orElse(null);
        if (facility != null) {
            facility.setName(facilityDetails.getName());
            facility.setDescription(facilityDetails.getDescription());
            facility.setImageUrl(facilityDetails.getImageUrl());
            facility.setIcon(facilityDetails.getIcon());
            facility.setDisplayOrder(facilityDetails.getDisplayOrder());
            facility.setIsActive(facilityDetails.getIsActive());
            return facilityRepository.save(facility);
        }
        return null;
    }
    
    public void deleteFacility(Long id) {
        facilityRepository.deleteById(id);
    }
}
