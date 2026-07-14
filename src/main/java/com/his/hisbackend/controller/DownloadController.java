package com.his.hisbackend.controller;

import com.his.hisbackend.model.Download;
import com.his.hisbackend.service.DownloadService;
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
public class DownloadController {
    
    private final DownloadService downloadService;
    private final CloudinaryService cloudinaryService;
    
    public DownloadController(DownloadService downloadService, CloudinaryService cloudinaryService) {
        this.downloadService = downloadService;
        this.cloudinaryService = cloudinaryService;
    }
    
    @GetMapping("/public/downloads")
    public ResponseEntity<List<Download>> getActiveDownloads() {
        return ResponseEntity.ok(downloadService.getActiveDownloads());
    }
    
    @GetMapping("/public/downloads/category/{category}")
    public ResponseEntity<List<Download>> getDownloadsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(downloadService.getActiveDownloads().stream()
            .filter(d -> category.equals(d.getCategory()))
            .toList());
    }
    
    @GetMapping("/admin/downloads")
    public ResponseEntity<List<Download>> getAllDownloads() {
        return ResponseEntity.ok(downloadService.getAllDownloads());
    }
    
    @GetMapping("/admin/downloads/{id}")
    public ResponseEntity<Download> getDownloadById(@PathVariable Long id) {
        Download download = downloadService.getDownloadById(id);
        return download != null ? ResponseEntity.ok(download) : ResponseEntity.notFound().build();
    }
    
    @PostMapping("/admin/downloads/upload")
    public ResponseEntity<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "File is empty"));
            }
            String fileUrl = cloudinaryService.uploadImage(file);
            return ResponseEntity.ok(Map.of("url", fileUrl));
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of("error", "Failed to upload file: " + e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of("error", "Server error: " + e.getMessage()));
        }
    }
    
    @PostMapping("/admin/downloads")
    public ResponseEntity<Download> createDownload(@RequestBody Download download) {
        return ResponseEntity.ok(downloadService.createDownload(download));
    }
    
    @PutMapping("/admin/downloads/{id}")
    public ResponseEntity<Download> updateDownload(@PathVariable Long id, @RequestBody Download download) {
        Download updated = downloadService.updateDownload(id, download);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/downloads/{id}")
    public ResponseEntity<Void> deleteDownload(@PathVariable Long id) {
        downloadService.deleteDownload(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/public/downloads/{id}/download")
    public ResponseEntity<Download> incrementDownloadCount(@PathVariable Long id) {
        Download download = downloadService.incrementDownloadCount(id);
        return download != null ? ResponseEntity.ok(download) : ResponseEntity.notFound().build();
    }
}
