package com.sleep.helper.dto;

import lombok.Data;

@Data
public class SleepStatDTO {
    /** 日期 */
    private String date;
    /** 睡眠时长 */
    private Double duration;
    /** 睡眠质量 */
    private Integer quality;
    /** 是否达标 */
    private Integer isStandard;

    /* 统计聚合字段 */
    private Double avgDuration;
    private Double avgQuality;
    private Long standardDays;
    private Long totalDays;
    private Double standardRate;
}
