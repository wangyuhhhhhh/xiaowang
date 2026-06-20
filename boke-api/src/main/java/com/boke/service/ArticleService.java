package com.boke.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.boke.entity.Article;

import java.util.List;

public interface ArticleService extends IService<Article> {
    void addArticle(Article article, List<Long> tagIds);
    void updateArticle(Article article, List<Long> tagIds);
    void deleteArticle(Long id);
    void updateStatus(Long id, Integer status);
    Long getTotalViews();
}
