package com.sleep.helper.controller;

import com.sleep.helper.common.Constant;
import com.sleep.helper.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpSession;

@Controller
public class HomeController {

    /** 用户端首页 */
    @GetMapping({"/", "/index", "/home"})
    public String index(Model model, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        if (user != null) {
            model.addAttribute("user", user);
        }
        return "user/home";
    }
}
