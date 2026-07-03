package com.blog.service;

import com.blog.model.Article;
import com.blog.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    public List<Article> findAll() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public List<Article> findByCategory(String category) {
        return repository.findByCategoryOrderByCreatedAtDesc(category);
    }

    public Optional<Article> findById(Long id) {
        return repository.findById(id);
    }

    public Article save(Article article) {
        return repository.save(article);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public List<String> findAllCategories() {
        return repository.findAllCategories();
    }
}
