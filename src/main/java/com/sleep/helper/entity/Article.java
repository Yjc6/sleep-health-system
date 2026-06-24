package com.sleep.helper.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Article {
    private Long articleId;
    private String title;
    private String category;
    private String author;
    private String summary;
    private String content;
    private String coverImage;
    private Integer readCount;
    private Integer status;
    private Date publishTime;
    private Date createTime;
    private Date updateTime;
}
