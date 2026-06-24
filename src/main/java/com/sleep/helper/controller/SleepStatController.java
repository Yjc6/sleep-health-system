package com.sleep.helper.controller;

import com.sleep.helper.common.Constant;
import com.sleep.helper.common.Result;
import com.sleep.helper.entity.User;
import com.sleep.helper.service.SleepStatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.Map;

@Controller
@RequestMapping("/stat")
public class SleepStatController {

    @Autowired
    private SleepStatService sleepStatService;

    /** 统计页面 */
    @GetMapping("/index")
    public String index(Model model, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        model.addAttribute("today", sleepStatService.todayOverview(user.getUserId()));
        model.addAttribute("week", sleepStatService.weekStat(user.getUserId()));
        model.addAttribute("month", sleepStatService.monthStat(user.getUserId()));
        model.addAttribute("advice", sleepStatService.generateAdvice(user.getUserId()));
        return "user/stat/index";
    }

    /** 获取今日概况 */
    @GetMapping("/today")
    @ResponseBody
    public Result today(HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        Map<String, Object> data = sleepStatService.todayOverview(user.getUserId());
        return Result.success(data);
    }

    /** 获取周统计 */
    @GetMapping("/week")
    @ResponseBody
    public Result week(HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        Map<String, Object> data = sleepStatService.weekStat(user.getUserId());
        return Result.success(data);
    }

    /** 获取月统计 */
    @GetMapping("/month")
    @ResponseBody
    public Result month(HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        Map<String, Object> data = sleepStatService.monthStat(user.getUserId());
        return Result.success(data);
    }
}
