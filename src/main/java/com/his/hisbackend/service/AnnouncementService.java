package com.his.hisbackend.service;

import com.his.hisbackend.model.Announcement;
import com.his.hisbackend.repository.AnnouncementRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnnouncementService {
    
    private final AnnouncementRepository announcementRepository;
    
    public AnnouncementService(AnnouncementRepository announcementRepository) {
        this.announcementRepository = announcementRepository;
    }
    
    public List<Announcement> getAllAnnouncements() {
        return announcementRepository.findAll();
    }
    
    public List<Announcement> getActiveAnnouncements() {
        return announcementRepository.findByIsActiveTrueOrderByCreatedAtDesc();
    }
    
    public Announcement getAnnouncementById(Long id) {
        return announcementRepository.findById(id).orElse(null);
    }
    
    public Announcement createAnnouncement(Announcement announcement) {
        return announcementRepository.save(announcement);
    }
    
    public Announcement updateAnnouncement(Long id, Announcement announcementDetails) {
        Announcement announcement = announcementRepository.findById(id).orElse(null);
        if (announcement != null) {
            announcement.setTitle(announcementDetails.getTitle());
            announcement.setContent(announcementDetails.getContent());
            announcement.setPriority(announcementDetails.getPriority());
            announcement.setIsActive(announcementDetails.getIsActive());
            announcement.setExpiresAt(announcementDetails.getExpiresAt());
            return announcementRepository.save(announcement);
        }
        return null;
    }
    
    public void deleteAnnouncement(Long id) {
        announcementRepository.deleteById(id);
    }
}
