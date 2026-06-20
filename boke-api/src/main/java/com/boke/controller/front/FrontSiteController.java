package com.boke.controller.front;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.boke.common.Result;
import com.boke.entity.User;
import com.boke.mapper.UserMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/front/site")
public class FrontSiteController {

    private final UserMapper userMapper;

    public FrontSiteController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @GetMapping("/info")
    public Result<Map<String, Object>> info() {
        User user = userMapper.selectOne(null);
        if (user == null) {
            return Result.success(new HashMap<>());
        }
        Map<String, Object> data = new HashMap<>();
        data.put("siteName", user.getSiteName());
        data.put("siteIntro", user.getSiteIntro());
        data.put("bio", user.getBio());
        data.put("avatar", user.getAvatar());
        data.put("nickname", user.getNickname());
        data.put("siteCreateTime", user.getSiteCreateTime());
        return Result.success(data);
    }
}
