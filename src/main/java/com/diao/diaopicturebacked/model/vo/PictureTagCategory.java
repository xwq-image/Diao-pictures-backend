package com.diao.diaopicturebacked.model.vo;

import lombok.Data;

import java.util.List;

/**
 * @return
 */
@Data
public class PictureTagCategory {


    /**
     * 标签列表
     */
    private List<String> tagList;

    /**
     * 分类列表
     */
    private List<String> categoryList;
}
