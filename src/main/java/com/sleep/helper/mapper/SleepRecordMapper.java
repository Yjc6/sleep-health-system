package com.sleep.helper.mapper;

import com.sleep.helper.entity.SleepRecord;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface SleepRecordMapper {

    int insert(SleepRecord record);

    int updateById(SleepRecord record);

    int deleteById(@Param("recordId") Long recordId);

    SleepRecord selectById(@Param("recordId") Long recordId);

    List<SleepRecord> selectByUserId(@Param("userId") Long userId);

    List<SleepRecord> selectByDateRange(@Param("userId") Long userId,
                                         @Param("startDate") String startDate,
                                         @Param("endDate") String endDate);

    List<SleepRecord> selectByUserIdAndDate(@Param("userId") Long userId,
                                             @Param("sleepDate") String sleepDate);

    /** 统计某用户平均睡眠时长 */
    Double selectAvgDuration(@Param("userId") Long userId,
                             @Param("startDate") String startDate,
                             @Param("endDate") String endDate);

    /** 统计达标天数 */
    Long selectStandardDays(@Param("userId") Long userId,
                            @Param("startDate") String startDate,
                            @Param("endDate") String endDate);

    /** 统计总记录数 */
    Long selectCountByDateRange(@Param("userId") Long userId,
                                @Param("startDate") String startDate,
                                @Param("endDate") String endDate);
}
