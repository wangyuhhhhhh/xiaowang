package com.boke.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.boke.common.BusinessException;
import com.boke.entity.Article;
import com.boke.entity.ArticleTag;
import com.boke.mapper.ArticleMapper;
import com.boke.mapper.ArticleTagMapper;
import com.boke.service.ArticleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final ArticleMapper articleMapper;
    private final ArticleTagMapper articleTagMapper;

    public ArticleServiceImpl(ArticleMapper articleMapper, ArticleTagMapper articleTagMapper) {
        this.articleMapper = articleMapper;
        this.articleTagMapper = articleTagMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addArticle(Article article, List<Long> tagIds) {
        article.setViewCount(0);
        save(article);
        saveArticleTags(article.getId(), tagIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateArticle(Article article, List<Long> tagIds) {
        Article exist = getById(article.getId());
        if (exist == null) {
            throw new BusinessException("文章不存在");
        }
        article.setViewCount(null);
        updateById(article);
        articleTagMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<ArticleTag>()
                .eq(ArticleTag::getArticleId, article.getId()));
        saveArticleTags(article.getId(), tagIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteArticle(Long id) {
        Article article = getById(id);
        if (article == null) {
            throw new BusinessException("文章不存在");
        }
        removeById(id);
        articleTagMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<ArticleTag>()
                .eq(ArticleTag::getArticleId, id));
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        Article article = getById(id);
        if (article == null) {
            throw new BusinessException("文章不存在");
        }
        article.setStatus(status);
        updateById(article);
    }

    @Override
    public Long getTotalViews() {
        return articleMapper.selectTotalViews();
    }

    private void saveArticleTags(Long articleId, List<Long> tagIds) {
        if (tagIds != null && !tagIds.isEmpty()) {
            for (Long tagId : tagIds) {
                ArticleTag at = new ArticleTag();
                at.setArticleId(articleId);
                at.setTagId(tagId);
                articleTagMapper.insert(at);
            }
        }
    }
}
