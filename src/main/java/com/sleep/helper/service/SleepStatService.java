package com.sleep.helper.service;

import com.sleep.helper.dto.SleepStatDTO;

import java.util.Map;

public interface SleepStatService {

    /** 今日概况 */
    Map<String, Object> todayOverview(Long userId);

    /** 周统计 */
    Map<String, Object> weekStat(Long userId);

    /** 月统计 */
    Map<String, Object> monthStat(Long userId);

    /** 生成个性化建议 */
    String generateAdvice(Long userId);
}
