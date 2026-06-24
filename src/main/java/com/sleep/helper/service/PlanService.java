package com.sleep.helper.service;

import com.sleep.helper.entity.SleepPlan;

import java.util.List;

public interface PlanService {

    boolean add(SleepPlan plan);

    boolean update(SleepPlan plan);

    boolean delete(Long planId);

    SleepPlan getById(Long planId);

    SleepPlan getByUserId(Long userId);

    List<SleepPlan> getAllByUserId(Long userId);
}
