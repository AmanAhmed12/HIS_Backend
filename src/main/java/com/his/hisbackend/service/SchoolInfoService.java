package com.his.hisbackend.service;

import com.his.hisbackend.model.SchoolInfo;
import com.his.hisbackend.repository.SchoolInfoRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Service
public class SchoolInfoService {
    
    private static final Logger logger = LoggerFactory.getLogger(SchoolInfoService.class);
    
    private final SchoolInfoRepository schoolInfoRepository;
    
    public SchoolInfoService(SchoolInfoRepository schoolInfoRepository) {
        this.schoolInfoRepository = schoolInfoRepository;
    }
    
    public List<SchoolInfo> getAllSchoolInfo() {
        List<SchoolInfo> all = schoolInfoRepository.findAll();
        logger.info("Retrieved all school info, count: {}", all.size());
        logger.info("All categories in database: {}", all.stream().map(SchoolInfo::getCategory).distinct().toList());
        all.forEach(item -> logger.info("  - ID: {}, Category: '{}', Key: '{}'", item.getId(), item.getCategory(), item.getKey()));
        return all;
    }
    
    public List<SchoolInfo> getSchoolInfoByCategory(String category) {
        List<SchoolInfo> byCategory = schoolInfoRepository.findByCategoryIgnoreCase(category);
        logger.info("Retrieved school info for category '{}' (case-insensitive), count: {}", category, byCategory.size());
        return byCategory;
    }
    
    public Optional<SchoolInfo> getSchoolInfoByKey(String key) {
        Optional<SchoolInfo> byKey = schoolInfoRepository.findByKey(key);
        logger.info("Retrieved school info for key '{}', found: {}", key, byKey.isPresent());
        return byKey;
    }
    
    public SchoolInfo createSchoolInfo(SchoolInfo schoolInfo) {
        logger.info("Creating school info: key={}, category={}", schoolInfo.getKey(), schoolInfo.getCategory());
        SchoolInfo saved = schoolInfoRepository.save(schoolInfo);
        logger.info("Created school info with id: {}", saved.getId());
        return saved;
    }
    
    public SchoolInfo updateSchoolInfo(Long id, SchoolInfo schoolInfoDetails) {
        logger.info("Updating school info with id: {}", id);
        SchoolInfo schoolInfo = schoolInfoRepository.findById(id).orElse(null);
        if (schoolInfo != null) {
            schoolInfo.setKey(schoolInfoDetails.getKey());
            schoolInfo.setValue(schoolInfoDetails.getValue());
            schoolInfo.setCategory(schoolInfoDetails.getCategory());
            SchoolInfo updated = schoolInfoRepository.save(schoolInfo);
            logger.info("Updated school info with id: {}", updated.getId());
            return updated;
        }
        logger.warn("School info with id {} not found for update", id);
        return null;
    }
    
    public void deleteSchoolInfo(Long id) {
        logger.info("Deleting school info with id: {}", id);
        schoolInfoRepository.deleteById(id);
    }
}
