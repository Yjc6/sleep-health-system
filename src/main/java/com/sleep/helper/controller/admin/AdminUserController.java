package com.sleep.helper.controller.admin;

import com.sleep.helper.common.Result;
import com.sleep.helper.mapper.UserMapper;
import com.sleep.helper.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/user")
public class AdminUserController {

    @Autowired
    private UserMapper userMapper;

    /** 用户列表 */
    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) String keyword) {
        List<User> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = userMapper.selectByKeyword(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            list = userMapper.selectAll();
        }
        model.addAttribute("userList", list);
        return "admin/user/list";
    }

    /** 启用/禁用用户 */
    @PostMapping("/status/{userId}")
    @ResponseBody
    public Result toggleStatus(@PathVariable Long userId, @RequestParam Integer status) {
        userMapper.updateStatus(userId, status);
        return Result.success();
    }
}
