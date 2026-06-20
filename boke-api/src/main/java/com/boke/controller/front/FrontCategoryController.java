package com.boke.controller.front;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.boke.common.Result;
import com.boke.entity.Article;
import com.boke.entity.Category;
import com.boke.mapper.ArticleMapper;
import com.boke.service.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/front/category")
public class FrontCategoryController {

    private final CategoryService categoryService;
    private final ArticleMapper articleMapper;

    public FrontCategoryController(CategoryService categoryService, ArticleMapper articleMapper) {
        this.categoryService = categoryService;
        this.articleMapper = articleMapper;
    }

    @GetMapping("/list")
    public Result<List<CategoryStatsVO>> list() {
        List<Category> categories = categoryService.list();
        List<CategoryStatsVO> voList = categories.stream().map(c -> {
            CategoryStatsVO vo = new CategoryStatsVO();
            vo.setId(c.getId());
            vo.setName(c.getName());
            vo.setDescription(c.getDescription());
            long count = articleMapper.selectCount(new LambdaQueryWrapper<Article>()
                    .eq(Article::getCategoryId, c.getId())
                    .eq(Article::getStatus, 1));
            vo.setCount((int) count);
            return vo;
        }).collect(Collectors.toList());
        return Result.success(voList);
    }

    @lombok.Data
    public static class CategoryStatsVO {
        private Long id;
        private String name;
        private String description;
        private int count;
    }
}
