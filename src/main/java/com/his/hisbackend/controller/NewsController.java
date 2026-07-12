package com.his.hisbackend.controller;

import com.his.hisbackend.model.News;
import com.his.hisbackend.service.CloudinaryService;
import com.his.hisbackend.service.NewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class NewsController {
    
    private final NewsService newsService;
    private final CloudinaryService cloudinaryService;
    
    public NewsController(NewsService newsService, CloudinaryService cloudinaryService) {
        this.newsService = newsService;
        this.cloudinaryService = cloudinaryService;
    }
    
    @GetMapping("/public/news")
    public ResponseEntity<List<News>> getPublishedNews() {
        return ResponseEntity.ok(newsService.getPublishedNews());
    }
    
    @GetMapping("/admin/news")
    public ResponseEntity<List<News>> getAllNews() {
        return ResponseEntity.ok(newsService.getAllNews());
    }
    
    @GetMapping("/admin/news/{id}")
    public ResponseEntity<News> getNewsById(@PathVariable Long id) {
        News news = newsService.getNewsById(id);
        return news != null ? ResponseEntity.ok(news) : ResponseEntity.notFound().build();
    }
    
    @PostMapping("/admin/news/upload")
    public ResponseEntity<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String imageUrl = cloudinaryService.uploadImage(file);
            return ResponseEntity.ok(Map.of("url", imageUrl));
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Failed to upload image"));
        }
    }
    
    @PostMapping("/admin/news")
    public ResponseEntity<News> createNews(@RequestBody News news) {
        return ResponseEntity.ok(newsService.createNews(news));
    }
    
    @PutMapping("/admin/news/{id}")
    public ResponseEntity<News> updateNews(@PathVariable Long id, @RequestBody News news) {
        News updated = newsService.updateNews(id, news);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/news/{id}")
    public ResponseEntity<Void> deleteNews(@PathVariable Long id) {
        newsService.deleteNews(id);
        return ResponseEntity.ok().build();
    }
}
