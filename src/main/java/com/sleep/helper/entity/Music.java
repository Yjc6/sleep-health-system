package com.sleep.helper.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Music {
    private Long musicId;
    private String musicName;
    private String category;
    private String artist;
    private Integer duration;
    private String musicUrl;
    private String coverImage;
    private String description;
    private Integer playCount;
    private Integer status;
    private Date createTime;
}
