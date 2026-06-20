package com.boke.controller.front;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.boke.common.Result;
import com.boke.entity.Article;
import com.boke.entity.ArticleTag;
import com.boke.entity.Tag;
import com.boke.mapper.ArticleMapper;
import com.boke.mapper.ArticleTagMapper;
import com.boke.service.TagService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/front/tag")
public class FrontTagController {

    private final TagService tagService;
    private final ArticleTagMapper articleTagMapper;
    private final ArticleMapper articleMapper;

    public FrontTagController(TagService tagService, ArticleTagMapper articleTagMapper, ArticleMapper articleMapper) {
        this.tagService = tagService;
        this.articleTagMapper = articleTagMapper;
        this.articleMapper = articleMapper;
    }

    @GetMapping("/list")
    public Result<List<TagStatsVO>> list() {
        List<Tag> tags = tagService.list();
        List<TagStatsVO> voList = tags.stream().map(t -> {
            TagStatsVO vo = new TagStatsVO();
            vo.setId(t.getId());
            vo.setName(t.getName());
            long count = articleTagMapper.selectCount(new LambdaQueryWrapper<ArticleTag>()
                    .eq(ArticleTag::getTagId, t.getId()));
            vo.setCount((int) count);
            return vo;
        }).collect(Collectors.toList());
        return Result.success(voList);
    }

    @GetMapping("/cloud")
    public Result<List<TagCloudVO>> cloud() {
        List<Tag> tags = tagService.list();
        List<TagCloudVO> voList = tags.stream().map(t -> {
            TagCloudVO vo = new TagCloudVO();
            vo.setId(t.getId());
            vo.setName(t.getName());
            long count = articleTagMapper.selectCount(new LambdaQueryWrapper<ArticleTag>()
                    .eq(ArticleTag::getTagId, t.getId()));
            vo.setCount((int) count);
            return vo;
        }).collect(Collectors.toList());
        int maxCount = voList.stream().mapToInt(TagCloudVO::getCount).max().orElse(1);
        for (TagCloudVO vo : voList) {
            vo.setWeight((int) Math.ceil((double) vo.getCount() / maxCount * 5));
        }
        return Result.success(voList);
    }

    @lombok.Data
    public static class TagStatsVO {
        private Long id;
        private String name;
        private int count;
    }

    @lombok.Data
    public static class TagCloudVO {
        private Long id;
        private String name;
        private int count;
        private int weight;
    }
}
