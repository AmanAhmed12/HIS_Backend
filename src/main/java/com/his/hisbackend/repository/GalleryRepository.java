package com.his.hisbackend.repository;

import com.his.hisbackend.model.Gallery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GalleryRepository extends JpaRepository<Gallery, Long> {
    List<Gallery> findByIsActiveTrueOrderByDisplayOrderAsc();
    List<Gallery> findByCategoryAndIsActiveTrueOrderByDisplayOrderAsc(String category);
}
