package com.his.hisbackend.service;

import com.his.hisbackend.model.SchoolInfo;
import com.his.hisbackend.repository.SchoolInfoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchoolInfoService {
    
    private final SchoolInfoRepository schoolInfoRepository;
    
    public SchoolInfoService(SchoolInfoRepository schoolInfoRepository) {
        this.schoolInfoRepository = schoolInfoRepository;
    }
    
    public List<SchoolInfo> getAllSchoolInfo() {
        return schoolInfoRepository.findAll();
    }
    
    public List<SchoolInfo> getSchoolInfoByCategory(String category) {
        return schoolInfoRepository.findByCategory(category);
    }
    
    public Optional<SchoolInfo> getSchoolInfoByKey(String key) {
        return schoolInfoRepository.findByKey(key);
    }
    
    public SchoolInfo createSchoolInfo(SchoolInfo schoolInfo) {
        return schoolInfoRepository.save(schoolInfo);
    }
    
    public SchoolInfo updateSchoolInfo(Long id, SchoolInfo schoolInfoDetails) {
        SchoolInfo schoolInfo = schoolInfoRepository.findById(id).orElse(null);
        if (schoolInfo != null) {
            schoolInfo.setKey(schoolInfoDetails.getKey());
            schoolInfo.setValue(schoolInfoDetails.getValue());
            schoolInfo.setCategory(schoolInfoDetails.getCategory());
            return schoolInfoRepository.save(schoolInfo);
        }
        return null;
    }
    
    public void deleteSchoolInfo(Long id) {
        schoolInfoRepository.deleteById(id);
    }
}
