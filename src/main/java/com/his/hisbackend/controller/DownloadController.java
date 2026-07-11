package com.his.hisbackend.controller;

import com.his.hisbackend.model.Download;
import com.his.hisbackend.service.DownloadService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class DownloadController {
    
    private final DownloadService downloadService;
    
    public DownloadController(DownloadService downloadService) {
        this.downloadService = downloadService;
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
