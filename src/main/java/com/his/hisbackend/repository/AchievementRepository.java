package com.his.hisbackend.repository;

import com.his.hisbackend.model.Achievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    List<Achievement> findByIsActiveTrueOrderByDisplayOrderAsc();
    List<Achievement> findByCategoryAndIsActiveTrueOrderByDisplayOrderAsc(String category);
}
