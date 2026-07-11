package com.his.hisbackend.controller;

import com.his.hisbackend.model.Gallery;
import com.his.hisbackend.service.GalleryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class GalleryController {
    
    private final GalleryService galleryService;
    
    public GalleryController(GalleryService galleryService) {
        this.galleryService = galleryService;
    }
    
    @GetMapping("/public/gallery")
    public ResponseEntity<List<Gallery>> getActiveGallery() {
        return ResponseEntity.ok(galleryService.getActiveGallery());
    }
    
    @GetMapping("/admin/gallery")
    public ResponseEntity<List<Gallery>> getAllGallery() {
        return ResponseEntity.ok(galleryService.getAllGallery());
    }
    
    @GetMapping("/admin/gallery/{id}")
    public ResponseEntity<Gallery> getGalleryById(@PathVariable Long id) {
        Gallery gallery = galleryService.getGalleryById(id);
        return gallery != null ? ResponseEntity.ok(gallery) : ResponseEntity.notFound().build();
    }
    
    @PostMapping("/admin/gallery")
    public ResponseEntity<Gallery> createGallery(@RequestBody Gallery gallery) {
        return ResponseEntity.ok(galleryService.createGallery(gallery));
    }
    
    @PutMapping("/admin/gallery/{id}")
    public ResponseEntity<Gallery> updateGallery(@PathVariable Long id, @RequestBody Gallery gallery) {
        Gallery updated = galleryService.updateGallery(id, gallery);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/gallery/{id}")
    public ResponseEntity<Void> deleteGallery(@PathVariable Long id) {
        galleryService.deleteGallery(id);
        return ResponseEntity.ok().build();
    }
}
