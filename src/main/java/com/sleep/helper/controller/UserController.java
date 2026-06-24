package com.sleep.helper.controller;

import com.sleep.helper.common.Constant;
import com.sleep.helper.common.Result;
import com.sleep.helper.entity.User;
import com.sleep.helper.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    /** 登录页面 */
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    /** 注册页面 */
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    /** 执行登录 */
    @PostMapping("/doLogin")
    @ResponseBody
    public Result doLogin(String username, String password, HttpSession session) {
        User user = userService.login(username, password);
        if (user != null) {
            session.setAttribute(Constant.USER_SESSION, user);
            return Result.success();
        }
        return Result.error("用户名或密码错误");
    }

    /** 执行注册 */
    @PostMapping("/doRegister")
    @ResponseBody
    public Result doRegister(User user) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return Result.error("密码不能为空");
        }
        boolean success = userService.register(user);
        return success ? Result.success() : Result.error("用户名已存在");
    }

    /** 退出登录 */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    /** 个人信息页面 */
    @GetMapping("/profile")
    public String profile(Model model, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        model.addAttribute("user", userService.getById(user.getUserId()));
        return "user/profile";
    }

    /** 更新个人信息 */
    @PostMapping("/profile/update")
    @ResponseBody
    public Result updateProfile(User user, HttpSession session) {
        User sessionUser = (User) session.getAttribute(Constant.USER_SESSION);
        user.setUserId(sessionUser.getUserId());
        boolean success = userService.updateProfile(user);
        if (success) {
            // 更新session中的用户信息
            User updated = userService.getById(sessionUser.getUserId());
            session.setAttribute(Constant.USER_SESSION, updated);
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /** 修改密码 */
    @PostMapping("/profile/updatePassword")
    @ResponseBody
    public Result updatePassword(String oldPassword, String newPassword, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        boolean success = userService.updatePassword(user.getUserId(), oldPassword, newPassword);
        return success ? Result.success() : Result.error("原密码错误");
    }
}
