package com.sleep.helper.controller;

import com.sleep.helper.common.Constant;
import com.sleep.helper.common.Result;
import com.sleep.helper.entity.SleepRecord;
import com.sleep.helper.entity.User;
import com.sleep.helper.service.SleepRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/record")
public class SleepRecordController {

    @Autowired
    private SleepRecordService sleepRecordService;

    /** 睡眠记录列表页面 */
    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        List<SleepRecord> list = sleepRecordService.getByUserId(user.getUserId());
        model.addAttribute("recordList", list);
        return "user/record/list";
    }

    /** 添加记录 */
    @PostMapping("/add")
    @ResponseBody
    public Result add(@RequestBody SleepRecord record, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        record.setUserId(user.getUserId());
        boolean success = sleepRecordService.addRecord(record);
        return success ? Result.success() : Result.error("添加失败");
    }

    /** 获取记录详情 */
    @GetMapping("/detail/{id}")
    @ResponseBody
    public Result detail(@PathVariable Long id) {
        SleepRecord record = sleepRecordService.getById(id);
        return record != null ? Result.success(record) : Result.error("记录不存在");
    }

    /** 修改记录 */
    @PostMapping("/update")
    @ResponseBody
    public Result update(@RequestBody SleepRecord record) {
        boolean success = sleepRecordService.updateRecord(record);
        return success ? Result.success() : Result.error("修改失败");
    }

    /** 删除记录 */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result delete(@PathVariable Long id) {
        boolean success = sleepRecordService.deleteRecord(id);
        return success ? Result.success() : Result.error("删除失败");
    }
}
