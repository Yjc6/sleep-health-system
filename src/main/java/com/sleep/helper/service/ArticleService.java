package com.sleep.helper.service;

import com.sleep.helper.entity.Article;

import java.util.List;

public interface ArticleService {

    boolean add(Article article);

    boolean update(Article article);

    boolean delete(Long articleId);

    Article getById(Long articleId);

    List<Article> getAll();

    List<Article> getPublished();

    List<Article> getByCategory(String category);

    List<Article> search(String keyword);

    void incrementReadCount(Long articleId);
}
