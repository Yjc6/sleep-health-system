package com.sleep.helper.service;

import com.sleep.helper.entity.SleepRecord;

import java.util.List;

public interface SleepRecordService {

    boolean addRecord(SleepRecord record);

    boolean updateRecord(SleepRecord record);

    boolean deleteRecord(Long recordId);

    SleepRecord getById(Long recordId);

    List<SleepRecord> getByUserId(Long userId);

    List<SleepRecord> getByDateRange(Long userId, String startDate, String endDate);

    /** 获取周统计 */
    List<SleepRecord> getWeekRecords(Long userId);

    /** 获取月统计 */
    List<SleepRecord> getMonthRecords(Long userId);

    /** 周平均睡眠时长 */
    Double getWeekAvgDuration(Long userId);

    /** 月平均睡眠时长 */
    Double getMonthAvgDuration(Long userId);

    /** 周达标天数 */
    Long getWeekStandardDays(Long userId);

    /** 月达标天数 */
    Long getMonthStandardDays(Long userId);

    /** 周总记录数 */
    Long getWeekTotalDays(Long userId);

    /** 月总记录数 */
    Long getMonthTotalDays(Long userId);
}
