package com.sleep.helper.service.impl;

import com.sleep.helper.entity.SleepRecord;
import com.sleep.helper.service.SleepRecordService;
import com.sleep.helper.service.SleepStatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SleepStatServiceImpl implements SleepStatService {

    @Autowired
    private SleepRecordService sleepRecordService;

    @Override
    public Map<String, Object> todayOverview(Long userId) {
        Map<String, Object> overview = new HashMap<>();
        List<SleepRecord> weekRecords = sleepRecordService.getWeekRecords(userId);

        // 最近一条记录
        if (!weekRecords.isEmpty()) {
            SleepRecord latest = weekRecords.get(0);
            overview.put("lastDuration", latest.getDuration());
            overview.put("lastQuality", latest.getQuality());
            overview.put("lastStandard", latest.getIsStandard());
        } else {
            overview.put("lastDuration", 0.0);
            overview.put("lastQuality", 0);
            overview.put("lastStandard", 0);
        }

        overview.put("weekAvg", sleepRecordService.getWeekAvgDuration(userId));
        overview.put("weekStandardDays", sleepRecordService.getWeekStandardDays(userId));
        overview.put("weekTotalDays", sleepRecordService.getWeekTotalDays(userId));
        overview.put("advice", generateAdvice(userId));

        return overview;
    }

    @Override
    public Map<String, Object> weekStat(Long userId) {
        Map<String, Object> stat = new HashMap<>();
        List<SleepRecord> records = sleepRecordService.getWeekRecords(userId);
        stat.put("records", records);
        stat.put("avgDuration", sleepRecordService.getWeekAvgDuration(userId));
        stat.put("standardDays", sleepRecordService.getWeekStandardDays(userId));
        stat.put("totalDays", sleepRecordService.getWeekTotalDays(userId));
        return stat;
    }

    @Override
    public Map<String, Object> monthStat(Long userId) {
        Map<String, Object> stat = new HashMap<>();
        List<SleepRecord> records = sleepRecordService.getMonthRecords(userId);
        stat.put("records", records);
        stat.put("avgDuration", sleepRecordService.getMonthAvgDuration(userId));
        stat.put("standardDays", sleepRecordService.getMonthStandardDays(userId));
        stat.put("totalDays", sleepRecordService.getMonthTotalDays(userId));
        return stat;
    }

    @Override
    public String generateAdvice(Long userId) {
        Double weekAvg = sleepRecordService.getWeekAvgDuration(userId);
        if (weekAvg == null || weekAvg == 0.0) {
            return "暂无足够数据，请先记录几天的睡眠数据。";
        }
        StringBuilder advice = new StringBuilder();
        if (weekAvg < 6.0) {
            advice.append("本周平均睡眠时长不足6小时，严重不足！");
            advice.append("建议每天提前30分钟上床，避免睡前使用手机，营造安静睡眠环境。");
        } else if (weekAvg < 7.0) {
            advice.append("本周平均睡眠时长略低于推荐值。");
            advice.append("建议保持规律作息，适当增加睡眠时间至7-8小时。");
        } else if (weekAvg <= 9.0) {
            advice.append("本周睡眠状况良好，继续保持！");
            advice.append("可以尝试睡前冥想或听轻音乐进一步提升睡眠质量。");
        } else {
            advice.append("本周睡眠时长充足，注意不要过度睡眠。");
        }
        return advice.toString();
    }
}
