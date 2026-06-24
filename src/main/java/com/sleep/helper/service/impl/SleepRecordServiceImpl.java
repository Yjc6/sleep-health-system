package com.sleep.helper.service.impl;

import com.sleep.helper.entity.SleepRecord;
import com.sleep.helper.entity.User;
import com.sleep.helper.mapper.SleepRecordMapper;
import com.sleep.helper.service.SleepRecordService;
import com.sleep.helper.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class SleepRecordServiceImpl implements SleepRecordService {

    @Autowired
    private SleepRecordMapper sleepRecordMapper;

    private final SimpleDateFormat dateSdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    public boolean addRecord(SleepRecord record) {
        double duration = DateUtil.calculateDuration(record.getSleepTime(), record.getWakeTime());
        record.setDuration(duration);
        record.setIsStandard(duration >= 7.0 ? 1 : 0);
        record.setCreateTime(new Date());
        return sleepRecordMapper.insert(record) > 0;
    }

    @Override
    public boolean updateRecord(SleepRecord record) {
        if (record.getSleepTime() != null && record.getWakeTime() != null) {
            double duration = DateUtil.calculateDuration(record.getSleepTime(), record.getWakeTime());
            record.setDuration(duration);
            record.setIsStandard(duration >= 7.0 ? 1 : 0);
        }
        record.setUpdateTime(new Date());
        return sleepRecordMapper.updateById(record) > 0;
    }

    @Override
    public boolean deleteRecord(Long recordId) {
        return sleepRecordMapper.deleteById(recordId) > 0;
    }

    @Override
    public SleepRecord getById(Long recordId) {
        return sleepRecordMapper.selectById(recordId);
    }

    @Override
    public List<SleepRecord> getByUserId(Long userId) {
        return sleepRecordMapper.selectByUserId(userId);
    }

    @Override
    public List<SleepRecord> getByDateRange(Long userId, String startDate, String endDate) {
        return sleepRecordMapper.selectByDateRange(userId, startDate, endDate);
    }

    @Override
    public List<SleepRecord> getWeekRecords(Long userId) {
        String[] range = getWeekRange();
        return sleepRecordMapper.selectByDateRange(userId, range[0], range[1]);
    }

    @Override
    public List<SleepRecord> getMonthRecords(Long userId) {
        String[] range = getMonthRange();
        return sleepRecordMapper.selectByDateRange(userId, range[0], range[1]);
    }

    @Override
    public Double getWeekAvgDuration(Long userId) {
        String[] range = getWeekRange();
        Double avg = sleepRecordMapper.selectAvgDuration(userId, range[0], range[1]);
        return avg != null ? Math.round(avg * 100.0) / 100.0 : 0.0;
    }

    @Override
    public Double getMonthAvgDuration(Long userId) {
        String[] range = getMonthRange();
        Double avg = sleepRecordMapper.selectAvgDuration(userId, range[0], range[1]);
        return avg != null ? Math.round(avg * 100.0) / 100.0 : 0.0;
    }

    @Override
    public Long getWeekStandardDays(Long userId) {
        String[] range = getWeekRange();
        Long days = sleepRecordMapper.selectStandardDays(userId, range[0], range[1]);
        return days != null ? days : 0;
    }

    @Override
    public Long getMonthStandardDays(Long userId) {
        String[] range = getMonthRange();
        Long days = sleepRecordMapper.selectStandardDays(userId, range[0], range[1]);
        return days != null ? days : 0;
    }

    @Override
    public Long getWeekTotalDays(Long userId) {
        String[] range = getWeekRange();
        Long count = sleepRecordMapper.selectCountByDateRange(userId, range[0], range[1]);
        return count != null ? count : 0;
    }

    @Override
    public Long getMonthTotalDays(Long userId) {
        String[] range = getMonthRange();
        Long count = sleepRecordMapper.selectCountByDateRange(userId, range[0], range[1]);
        return count != null ? count : 0;
    }

    private String[] getWeekRange() {
        Calendar cal = Calendar.getInstance();
        String endDate = dateSdf.format(cal.getTime());
        cal.add(Calendar.DAY_OF_YEAR, -6);
        String startDate = dateSdf.format(cal.getTime());
        return new String[]{startDate, endDate};
    }

    private String[] getMonthRange() {
        Calendar cal = Calendar.getInstance();
        String endDate = dateSdf.format(cal.getTime());
        cal.add(Calendar.DAY_OF_YEAR, -29);
        String startDate = dateSdf.format(cal.getTime());
        return new String[]{startDate, endDate};
    }
}
