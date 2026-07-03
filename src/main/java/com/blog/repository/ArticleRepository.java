package com.blog.repository;

import com.blog.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findAllByOrderByCreatedAtDesc();
    List<Article> findByCategoryOrderByCreatedAtDesc(String category);

    @Query("SELECT DISTINCT a.category FROM Article a WHERE a.category IS NOT NULL AND a.category <> ''")
    List<String> findAllCategories();
}
