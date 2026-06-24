package com.sleep.helper.controller.admin;

import com.sleep.helper.common.Constant;
import com.sleep.helper.common.Result;
import com.sleep.helper.entity.Admin;
import com.sleep.helper.mapper.AdminMapper;
import com.sleep.helper.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminMapper adminMapper;

    /** 管理员登录页面 */
    @GetMapping("/login")
    public String loginPage() {
        return "admin/login";
    }

    /** 执行管理员登录 */
    @PostMapping("/doLogin")
    @ResponseBody
    public Result doLogin(String username, String password, HttpSession session) {
        Admin admin = adminMapper.selectByUsername(username);
        if (admin != null && MD5Util.verify(password, admin.getPassword())) {
            if (admin.getStatus() == 0) {
                return Result.error("账号已被禁用");
            }
            session.setAttribute(Constant.ADMIN_SESSION, admin);
            return Result.success();
        }
        return Result.error("用户名或密码错误");
    }

    /** 管理端首页 */
    @GetMapping({"/", "/index"})
    public String index(HttpSession session) {
        return "admin/index";
    }

    /** 退出登录 */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
