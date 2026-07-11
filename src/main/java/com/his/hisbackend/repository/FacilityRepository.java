package com.his.hisbackend.repository;

import com.his.hisbackend.model.Facility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacilityRepository extends JpaRepository<Facility, Long> {
    List<Facility> findByIsActiveTrueOrderByDisplayOrderAsc();
}
