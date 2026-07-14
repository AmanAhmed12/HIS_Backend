package com.his.hisbackend.controller;

import com.his.hisbackend.model.Achievement;
import com.his.hisbackend.service.AchievementService;
import com.his.hisbackend.service.CloudinaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class AchievementController {
    
    private final AchievementService achievementService;
    private final CloudinaryService cloudinaryService;
    
    public AchievementController(AchievementService achievementService, CloudinaryService cloudinaryService) {
        this.achievementService = achievementService;
        this.cloudinaryService = cloudinaryService;
    }
    
    @GetMapping("/public/achievements")
    public ResponseEntity<List<Achievement>> getActiveAchievements() {
        return ResponseEntity.ok(achievementService.getActiveAchievements());
    }
    
    @GetMapping("/admin/achievements")
    public ResponseEntity<List<Achievement>> getAllAchievements() {
        return ResponseEntity.ok(achievementService.getAllAchievements());
    }
    
    @GetMapping("/admin/achievements/{id}")
    public ResponseEntity<Achievement> getAchievementById(@PathVariable Long id) {
        Achievement achievement = achievementService.getAchievementById(id);
        return achievement != null ? ResponseEntity.ok(achievement) : ResponseEntity.notFound().build();
    }
    
    @PostMapping("/admin/achievements/upload")
    public ResponseEntity<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "File is empty"));
            }
            String imageUrl = cloudinaryService.uploadImage(file);
            return ResponseEntity.ok(Map.of("url", imageUrl));
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of("error", "Failed to upload image: " + e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of("error", "Server error: " + e.getMessage()));
        }
    }
    
    @PostMapping("/admin/achievements")
    public ResponseEntity<Achievement> createAchievement(@RequestBody Achievement achievement) {
        return ResponseEntity.ok(achievementService.createAchievement(achievement));
    }
    
    @PutMapping("/admin/achievements/{id}")
    public ResponseEntity<Achievement> updateAchievement(@PathVariable Long id, @RequestBody Achievement achievement) {
        Achievement updated = achievementService.updateAchievement(id, achievement);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/achievements/{id}")
    public ResponseEntity<Void> deleteAchievement(@PathVariable Long id) {
        achievementService.deleteAchievement(id);
        return ResponseEntity.ok().build();
    }
}
