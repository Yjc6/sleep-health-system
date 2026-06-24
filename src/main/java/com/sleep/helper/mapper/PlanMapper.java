package com.sleep.helper.mapper;

import com.sleep.helper.entity.SleepPlan;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface PlanMapper {

    int insert(SleepPlan plan);

    int updateById(SleepPlan plan);

    int deleteById(@Param("planId") Long planId);

    SleepPlan selectById(@Param("planId") Long planId);

    SleepPlan selectByUserId(@Param("userId") Long userId);

    List<SleepPlan> selectAllByUserId(@Param("userId") Long userId);
}
