package com.his.hisbackend.repository;

import com.his.hisbackend.model.Admission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdmissionRepository extends JpaRepository<Admission, Long> {
    List<Admission> findByIsReviewedFalseOrderByCreatedAtDesc();
    List<Admission> findAllByOrderByCreatedAtDesc();
    List<Admission> findByApplicationStatusOrderByCreatedAtDesc(String status);
}
