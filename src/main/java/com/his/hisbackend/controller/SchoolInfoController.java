package com.his.hisbackend.controller;

import com.his.hisbackend.model.SchoolInfo;
import com.his.hisbackend.service.SchoolInfoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class SchoolInfoController {
    
    private final SchoolInfoService schoolInfoService;
    
    public SchoolInfoController(SchoolInfoService schoolInfoService) {
        this.schoolInfoService = schoolInfoService;
    }
    
    @GetMapping("/public/school-info")
    public ResponseEntity<List<SchoolInfo>> getAllSchoolInfo() {
        return ResponseEntity.ok(schoolInfoService.getAllSchoolInfo());
    }
    
    @GetMapping("/public/school-info/category/{category}")
    public ResponseEntity<List<SchoolInfo>> getSchoolInfoByCategory(@PathVariable String category) {
        return ResponseEntity.ok(schoolInfoService.getSchoolInfoByCategory(category));
    }
    
    @GetMapping("/public/school-info/key/{key}")
    public ResponseEntity<SchoolInfo> getSchoolInfoByKey(@PathVariable String key) {
        return schoolInfoService.getSchoolInfoByKey(key)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/admin/school-info")
    public ResponseEntity<List<SchoolInfo>> getAllSchoolInfoAdmin() {
        return ResponseEntity.ok(schoolInfoService.getAllSchoolInfo());
    }
    
    @PostMapping("/admin/school-info")
    public ResponseEntity<SchoolInfo> createSchoolInfo(@RequestBody SchoolInfo schoolInfo) {
        return ResponseEntity.ok(schoolInfoService.createSchoolInfo(schoolInfo));
    }
    
    @PutMapping("/admin/school-info/{id}")
    public ResponseEntity<SchoolInfo> updateSchoolInfo(@PathVariable Long id, @RequestBody SchoolInfo schoolInfo) {
        SchoolInfo updated = schoolInfoService.updateSchoolInfo(id, schoolInfo);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/school-info/{id}")
    public ResponseEntity<Void> deleteSchoolInfo(@PathVariable Long id) {
        schoolInfoService.deleteSchoolInfo(id);
        return ResponseEntity.ok().build();
    }
}
