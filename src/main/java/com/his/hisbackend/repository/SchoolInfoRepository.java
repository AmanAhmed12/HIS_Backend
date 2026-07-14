package com.his.hisbackend.repository;

import com.his.hisbackend.model.SchoolInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SchoolInfoRepository extends JpaRepository<SchoolInfo, Long> {
    Optional<SchoolInfo> findByKey(String key);
    List<SchoolInfo> findByCategory(String category);
    
    @Query("SELECT s FROM SchoolInfo s WHERE LOWER(s.category) = LOWER(:category)")
    List<SchoolInfo> findByCategoryIgnoreCase(@Param("category") String category);
}
