package com.sleep.helper.service.impl;

import com.sleep.helper.entity.SleepPlan;
import com.sleep.helper.mapper.PlanMapper;
import com.sleep.helper.service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {

    @Autowired
    private PlanMapper planMapper;

    @Override
    public boolean add(SleepPlan plan) {
        plan.setStatus(1);
        plan.setCreateTime(new Date());
        return planMapper.insert(plan) > 0;
    }

    @Override
    public boolean update(SleepPlan plan) {
        return planMapper.updateById(plan) > 0;
    }

    @Override
    public boolean delete(Long planId) {
        return planMapper.deleteById(planId) > 0;
    }

    @Override
    public SleepPlan getById(Long planId) {
        return planMapper.selectById(planId);
    }

    @Override
    public SleepPlan getByUserId(Long userId) {
        return planMapper.selectByUserId(userId);
    }

    @Override
    public List<SleepPlan> getAllByUserId(Long userId) {
        return planMapper.selectAllByUserId(userId);
    }
}
