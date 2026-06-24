package com.sleep.helper.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SleepPlan {
    private Long planId;
    private Long userId;
    private String planSleepTime;
    private String planWakeTime;
    private Double targetDuration;
    private Date startDate;
    private Date endDate;
    private Integer status;
    private Date createTime;
}
