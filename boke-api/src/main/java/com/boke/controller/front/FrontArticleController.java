package com.boke.controller.front;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.boke.common.PageResult;
import com.boke.common.Result;
import com.boke.entity.Article;
import com.boke.entity.ArticleTag;
import com.boke.mapper.ArticleTagMapper;
import com.boke.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/front/article")
public class FrontArticleController {

    private final ArticleService articleService;
    private final ArticleTagMapper articleTagMapper;

    public FrontArticleController(ArticleService articleService, ArticleTagMapper articleTagMapper) {
        this.articleService = articleService;
        this.articleTagMapper = articleTagMapper;
    }

    @GetMapping("/list")
    public PageResult<Article> list(@RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "10") int size,
                                    @RequestParam(required = false) Long categoryId,
                                    @RequestParam(required = false) Long tagId,
                                    @RequestParam(required = false) String keyword) {
        Page<Article> p = new Page<>(page, size);
        List<Long> articleIds = null;
        if (tagId != null) {
            articleIds = articleTagMapper.selectList(
                    new LambdaQueryWrapper<ArticleTag>().eq(ArticleTag::getTagId, tagId))
                    .stream().map(ArticleTag::getArticleId).collect(Collectors.toList());
            if (articleIds.isEmpty()) {
                return PageResult.success(new Page<>(page, size));
            }
        }
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<Article>()
                .eq(Article::getStatus, 1)
                .eq(categoryId != null, Article::getCategoryId, categoryId)
                .in(articleIds != null, Article::getId, articleIds)
                .like(keyword != null, Article::getTitle, keyword)
                .orderByDesc(Article::getIsTop)
                .orderByDesc(Article::getCreateTime);
        return PageResult.success(articleService.page(p, wrapper));
    }

    @GetMapping("/{id}")
    public Result<Map<String, Object>> detail(@PathVariable Long id) {
        Article article = articleService.getById(id);
        if (article == null || article.getStatus() != 1) {
            return Result.notFound("文章不存在");
        }
        // 增加阅读量
        article.setViewCount(article.getViewCount() + 1);
        articleService.updateById(article);
        // 获取上下篇文章
        Article prev = articleService.getOne(new LambdaQueryWrapper<Article>()
                .eq(Article::getStatus, 1)
                .lt(Article::getId, id)
                .orderByDesc(Article::getId).last("LIMIT 1"));
        Article next = articleService.getOne(new LambdaQueryWrapper<Article>()
                .eq(Article::getStatus, 1)
                .gt(Article::getId, id)
                .orderByAsc(Article::getId).last("LIMIT 1"));
        Map<String, Object> data = new HashMap<>();
        data.put("article", article);
        data.put("prev", prev);
        data.put("next", next);
        return Result.success(data);
    }

    @GetMapping("/hot")
    public Result<List<Article>> hot() {
        List<Article> list = articleService.list(new LambdaQueryWrapper<Article>()
                .eq(Article::getStatus, 1)
                .orderByDesc(Article::getViewCount)
                .last("LIMIT 5"));
        return Result.success(list);
    }
}
