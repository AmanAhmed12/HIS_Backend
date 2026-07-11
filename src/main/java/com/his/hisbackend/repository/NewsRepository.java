package com.his.hisbackend.repository;

import com.his.hisbackend.model.News;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NewsRepository extends JpaRepository<News, Long> {
    List<News> findByIsPublishedTrueOrderByPublishedAtDesc();
    List<News> findByCategoryOrderByPublishedAtDesc(String category);
}
