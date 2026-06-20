package com.boke.controller.admin;

import com.boke.common.Result;
import com.boke.entity.Tag;
import com.boke.service.TagService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/tag")
public class AdminTagController {

    private final TagService tagService;

    public AdminTagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping("/list")
    public Result<List<Tag>> list() {
        return Result.success(tagService.list());
    }

    @PostMapping
    public Result<Long> add(@RequestBody Tag tag) {
        tagService.save(tag);
        return Result.success(tag.getId());
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        tagService.removeById(id);
        return Result.success();
    }
}
