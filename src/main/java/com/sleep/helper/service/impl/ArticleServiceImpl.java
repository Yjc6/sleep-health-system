package com.sleep.helper.service.impl;

import com.sleep.helper.entity.Article;
import com.sleep.helper.mapper.ArticleMapper;
import com.sleep.helper.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public boolean add(Article article) {
        article.setReadCount(0);
        article.setCreateTime(new Date());
        return articleMapper.insert(article) > 0;
    }

    @Override
    public boolean update(Article article) {
        article.setUpdateTime(new Date());
        return articleMapper.updateById(article) > 0;
    }

    @Override
    public boolean delete(Long articleId) {
        return articleMapper.deleteById(articleId) > 0;
    }

    @Override
    public Article getById(Long articleId) {
        articleMapper.incrementReadCount(articleId);
        return articleMapper.selectById(articleId);
    }

    @Override
    public List<Article> getAll() {
        return articleMapper.selectAll();
    }

    @Override
    public List<Article> getPublished() {
        return articleMapper.selectPublished();
    }

    @Override
    public List<Article> getByCategory(String category) {
        return articleMapper.selectByCategory(category);
    }

    @Override
    public List<Article> search(String keyword) {
        return articleMapper.selectByKeyword(keyword);
    }

    @Override
    public void incrementReadCount(Long articleId) {
        articleMapper.incrementReadCount(articleId);
    }
}
