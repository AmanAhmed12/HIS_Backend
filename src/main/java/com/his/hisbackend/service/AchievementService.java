package com.his.hisbackend.service;

import com.his.hisbackend.model.Achievement;
import com.his.hisbackend.repository.AchievementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AchievementService {
    
    private final AchievementRepository achievementRepository;
    
    public AchievementService(AchievementRepository achievementRepository) {
        this.achievementRepository = achievementRepository;
    }
    
    public List<Achievement> getAllAchievements() {
        return achievementRepository.findAll();
    }
    
    public List<Achievement> getActiveAchievements() {
        return achievementRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
    }
    
    public Achievement getAchievementById(Long id) {
        return achievementRepository.findById(id).orElse(null);
    }
    
    public Achievement createAchievement(Achievement achievement) {
        return achievementRepository.save(achievement);
    }
    
    public Achievement updateAchievement(Long id, Achievement achievementDetails) {
        Achievement achievement = achievementRepository.findById(id).orElse(null);
        if (achievement != null) {
            achievement.setTitle(achievementDetails.getTitle());
            achievement.setDescription(achievementDetails.getDescription());
            achievement.setImageUrl(achievementDetails.getImageUrl());
            achievement.setCategory(achievementDetails.getCategory());
            achievement.setAchievementDate(achievementDetails.getAchievementDate());
            achievement.setDisplayOrder(achievementDetails.getDisplayOrder());
            achievement.setIsActive(achievementDetails.getIsActive());
            return achievementRepository.save(achievement);
        }
        return null;
    }
    
    public void deleteAchievement(Long id) {
        achievementRepository.deleteById(id);
    }
}
