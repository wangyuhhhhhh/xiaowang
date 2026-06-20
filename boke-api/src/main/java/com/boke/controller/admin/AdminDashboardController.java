package com.boke.controller.admin;

import com.boke.common.Result;
import com.boke.service.ArticleService;
import com.boke.service.CategoryService;
import com.boke.service.TagService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminDashboardController {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final TagService tagService;

    public AdminDashboardController(ArticleService articleService, CategoryService categoryService, TagService tagService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.tagService = tagService;
    }

    @GetMapping("/dashboard")
    public Result<Map<String, Object>> dashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("articleCount", articleService.count());
        data.put("categoryCount", categoryService.count());
        data.put("tagCount", tagService.count());
        data.put("totalViews", articleService.getTotalViews());
        return Result.success(data);
    }
}
