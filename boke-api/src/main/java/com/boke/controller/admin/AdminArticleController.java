package com.boke.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.boke.common.PageResult;
import com.boke.common.Result;
import com.boke.entity.Article;
import com.boke.entity.ArticleTag;
import com.boke.mapper.ArticleTagMapper;
import com.boke.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/article")
public class AdminArticleController {

    private final ArticleService articleService;
    private final ArticleTagMapper articleTagMapper;

    public AdminArticleController(ArticleService articleService, ArticleTagMapper articleTagMapper) {
        this.articleService = articleService;
        this.articleTagMapper = articleTagMapper;
    }

    @GetMapping("/list")
    public PageResult<Article> list(@RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "10") int size,
                                    @RequestParam(required = false) String keyword,
                                    @RequestParam(required = false) Integer status) {
        Page<Article> p = new Page<>(page, size);
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<Article>()
                .like(keyword != null, Article::getTitle, keyword)
                .eq(status != null, Article::getStatus, status)
                .orderByDesc(Article::getIsTop)
                .orderByDesc(Article::getCreateTime);
        return PageResult.success(articleService.page(p, wrapper));
    }

    @GetMapping("/{id}")
    public Result<Article> getById(@PathVariable Long id) {
        Article article = articleService.getById(id);
        if (article == null) {
            return Result.notFound("文章不存在");
        }
        List<Long> tagIds = articleTagMapper.selectList(
                new LambdaQueryWrapper<ArticleTag>().eq(ArticleTag::getArticleId, id))
                .stream().map(ArticleTag::getTagId).collect(Collectors.toList());
        article.setTagIds(tagIds);
        return Result.success(article);
    }

    @PostMapping
    public Result<Long> add(@RequestBody Article article) {
        articleService.addArticle(article, article.getTagIds());
        return Result.success(article.getId());
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Article article) {
        article.setId(id);
        articleService.updateArticle(article, article.getTagIds());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return Result.success();
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        articleService.updateStatus(id, params.get("status"));
        return Result.success();
    }
}
