package com.his.hisbackend.controller;

import com.his.hisbackend.model.SchoolInfo;
import com.his.hisbackend.service.SchoolInfoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class SchoolInfoController {
    
    private static final Logger logger = LoggerFactory.getLogger(SchoolInfoController.class);
    
    private final SchoolInfoService schoolInfoService;
    
    public SchoolInfoController(SchoolInfoService schoolInfoService) {
        this.schoolInfoService = schoolInfoService;
    }
    
    @GetMapping("/public/school-info")
    public ResponseEntity<List<SchoolInfo>> getAllSchoolInfo() {
        logger.info("GET /public/school-info - retrieving all school info");
        return ResponseEntity.ok(schoolInfoService.getAllSchoolInfo());
    }
    
    @GetMapping("/public/school-info/category/{category}")
    public ResponseEntity<List<SchoolInfo>> getSchoolInfoByCategory(@PathVariable String category) {
        logger.info("GET /public/school-info/category/{} - retrieving school info by category", category);
        return ResponseEntity.ok(schoolInfoService.getSchoolInfoByCategory(category));
    }
    
    @GetMapping("/public/school-info/key/{key}")
    public ResponseEntity<SchoolInfo> getSchoolInfoByKey(@PathVariable String key) {
        logger.info("GET /public/school-info/key/{} - retrieving school info by key", key);
        return schoolInfoService.getSchoolInfoByKey(key)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/admin/school-info")
    public ResponseEntity<List<SchoolInfo>> getAllSchoolInfoAdmin() {
        logger.info("GET /admin/school-info - retrieving all school info (admin)");
        return ResponseEntity.ok(schoolInfoService.getAllSchoolInfo());
    }
    
    @PostMapping("/admin/school-info")
    public ResponseEntity<SchoolInfo> createSchoolInfo(@RequestBody SchoolInfo schoolInfo) {
        logger.info("POST /admin/school-info - creating school info: key={}, category={}", schoolInfo.getKey(), schoolInfo.getCategory());
        return ResponseEntity.ok(schoolInfoService.createSchoolInfo(schoolInfo));
    }
    
    @PutMapping("/admin/school-info/{id}")
    public ResponseEntity<SchoolInfo> updateSchoolInfo(@PathVariable Long id, @RequestBody SchoolInfo schoolInfo) {
        logger.info("PUT /admin/school-info/{} - updating school info", id);
        SchoolInfo updated = schoolInfoService.updateSchoolInfo(id, schoolInfo);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/school-info/{id}")
    public ResponseEntity<Void> deleteSchoolInfo(@PathVariable Long id) {
        logger.info("DELETE /admin/school-info/{} - deleting school info", id);
        schoolInfoService.deleteSchoolInfo(id);
        return ResponseEntity.ok().build();
    }
}
