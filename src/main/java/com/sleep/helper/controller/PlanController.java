package com.sleep.helper.controller;

import com.sleep.helper.common.Constant;
import com.sleep.helper.common.Result;
import com.sleep.helper.entity.SleepPlan;
import com.sleep.helper.entity.User;
import com.sleep.helper.service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/plan")
public class PlanController {

    @Autowired
    private PlanService planService;

    /** 计划管理页面 */
    @GetMapping("/index")
    public String index(Model model, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        SleepPlan plan = planService.getByUserId(user.getUserId());
        model.addAttribute("plan", plan);
        List<SleepPlan> history = planService.getAllByUserId(user.getUserId());
        model.addAttribute("historyList", history);
        return "user/plan/index";
    }

    /** 设置/更新计划 */
    @PostMapping("/save")
    @ResponseBody
    public Result save(@RequestBody SleepPlan plan, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        plan.setUserId(user.getUserId());
        // 检查是否已有计划
        SleepPlan exist = planService.getByUserId(user.getUserId());
        boolean success;
        if (exist != null) {
            plan.setPlanId(exist.getPlanId());
            success = planService.update(plan);
        } else {
            success = planService.add(plan);
        }
        return success ? Result.success() : Result.error("保存失败");
    }

    /** 删除计划 */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result delete(@PathVariable Long id) {
        boolean success = planService.delete(id);
        return success ? Result.success() : Result.error("删除失败");
    }
}
