package com.his.hisbackend.repository;

import com.his.hisbackend.model.Download;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DownloadRepository extends JpaRepository<Download, Long> {
    List<Download> findByIsActiveTrueOrderByDisplayOrderAsc();
    List<Download> findByCategoryAndIsActiveTrueOrderByDisplayOrderAsc(String category);
}
