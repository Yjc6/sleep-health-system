package com.sleep.helper.mapper;

import com.sleep.helper.entity.Article;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ArticleMapper {

    int insert(Article article);

    int updateById(Article article);

    int deleteById(@Param("articleId") Long articleId);

    Article selectById(@Param("articleId") Long articleId);

    List<Article> selectAll();

    List<Article> selectPublished();

    List<Article> selectByCategory(@Param("category") String category);

    List<Article> selectByKeyword(@Param("keyword") String keyword);

    int incrementReadCount(@Param("articleId") Long articleId);
}
