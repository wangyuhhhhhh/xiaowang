package com.boke.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.boke.entity.Article;
import org.apache.ibatis.annotations.Select;

public interface ArticleMapper extends BaseMapper<Article> {

    @Select("SELECT IFNULL(SUM(view_count), 0) FROM boke_article WHERE deleted = 0")
    Long selectTotalViews();
}
