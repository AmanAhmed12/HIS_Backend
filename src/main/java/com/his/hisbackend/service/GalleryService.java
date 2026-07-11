package com.his.hisbackend.service;

import com.his.hisbackend.model.Gallery;
import com.his.hisbackend.repository.GalleryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GalleryService {
    
    private final GalleryRepository galleryRepository;
    
    public GalleryService(GalleryRepository galleryRepository) {
        this.galleryRepository = galleryRepository;
    }
    
    public List<Gallery> getAllGallery() {
        return galleryRepository.findAll();
    }
    
    public List<Gallery> getActiveGallery() {
        return galleryRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
    }
    
    public Gallery getGalleryById(Long id) {
        return galleryRepository.findById(id).orElse(null);
    }
    
    public Gallery createGallery(Gallery gallery) {
        return galleryRepository.save(gallery);
    }
    
    public Gallery updateGallery(Long id, Gallery galleryDetails) {
        Gallery gallery = galleryRepository.findById(id).orElse(null);
        if (gallery != null) {
            gallery.setTitle(galleryDetails.getTitle());
            gallery.setDescription(galleryDetails.getDescription());
            gallery.setImageUrl(galleryDetails.getImageUrl());
            gallery.setCategory(galleryDetails.getCategory());
            gallery.setDisplayOrder(galleryDetails.getDisplayOrder());
            gallery.setIsActive(galleryDetails.getIsActive());
            return galleryRepository.save(gallery);
        }
        return null;
    }
    
    public void deleteGallery(Long id) {
        galleryRepository.deleteById(id);
    }
}
