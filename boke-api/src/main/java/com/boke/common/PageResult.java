package com.boke.common;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.List;

@Data
public class PageResult<T> {
    private int code;
    private String message;
    private PageData<T> data;

    public static <T> PageResult<T> success(Page<T> page) {
        PageResult<T> r = new PageResult<>();
        r.code = 200;
        r.message = "success";
        PageData<T> pd = new PageData<>();
        pd.setRecords(page.getRecords());
        pd.setTotal(page.getTotal());
        pd.setPage(page.getCurrent());
        pd.setSize(page.getSize());
        pd.setPages(page.getPages());
        r.data = pd;
        return r;
    }

    @Data
    public static class PageData<T> {
        private List<T> records;
        private long total;
        private long page;
        private long size;
        private long pages;
    }
}
