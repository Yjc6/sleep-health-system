package com.sleep.helper.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SleepRecord {
    private Long recordId;
    private Long userId;
    private Date sleepDate;
    private Date sleepTime;
    private Date wakeTime;
    private Double duration;
    private Integer quality;
    private String factors;
    private String remark;
    private Integer isStandard;
    private Date createTime;
    private Date updateTime;
}
