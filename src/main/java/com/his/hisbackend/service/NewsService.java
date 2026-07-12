package com.his.hisbackend.service;

import com.his.hisbackend.model.News;
import com.his.hisbackend.repository.NewsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NewsService {
    
    private final NewsRepository newsRepository;
    
    public NewsService(NewsRepository newsRepository) {
        this.newsRepository = newsRepository;
    }
    
    public List<News> getAllNews() {
        return newsRepository.findAll();
    }
    
    public List<News> getPublishedNews() {
        return newsRepository.findByIsPublishedTrueOrderByPublishedAtDesc();
    }
    
    public News getNewsById(Long id) {
        return newsRepository.findById(id).orElse(null);
    }
    
    public News createNews(News news) {
        return newsRepository.save(news);
    }
    
    public News updateNews(Long id, News newsDetails) {
        News news = newsRepository.findById(id).orElse(null);
        if (news != null) {
            news.setTitle(newsDetails.getTitle());
            news.setContent(newsDetails.getContent());
            news.setExcerpt(newsDetails.getExcerpt());
            news.setCategory(newsDetails.getCategory());
            news.setSlug(newsDetails.getSlug());
            news.setType(newsDetails.getType());
            news.setEventDate(newsDetails.getEventDate());
            news.setImageUrl(newsDetails.getImageUrl());
            news.setIsPublished(newsDetails.getIsPublished());
            if (newsDetails.getIsPublished() && news.getPublishedAt() == null) {
                news.setPublishedAt(LocalDateTime.now());
            }
            return newsRepository.save(news);
        }
        return null;
    }
    
    public void deleteNews(Long id) {
        newsRepository.deleteById(id);
    }
}
