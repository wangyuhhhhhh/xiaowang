package com.boke.controller.admin;

import com.boke.common.Result;
import com.boke.util.OssUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/admin")
public class AdminUploadController {

    private final OssUtil ossUtil;

    public AdminUploadController(OssUtil ossUtil) {
        this.ossUtil = ossUtil;
    }

    @PostMapping("/upload")
    public Result<String> upload(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return Result.error("文件为空");
        }
        String url = ossUtil.upload(file.getOriginalFilename(), file.getInputStream());
        return Result.success(url);
    }
}
