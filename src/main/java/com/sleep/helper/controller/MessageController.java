package com.sleep.helper.controller;

import com.sleep.helper.common.Constant;
import com.sleep.helper.common.Result;
import com.sleep.helper.entity.Message;
import com.sleep.helper.entity.User;
import com.sleep.helper.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    /** 留言列表页面 */
    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        List<Message> myList = messageService.getByUserId(user.getUserId());
        List<Message> allList = messageService.getAll();
        model.addAttribute("myMessages", myList);
        model.addAttribute("allMessages", allList);
        return "user/message/list";
    }

    /** 发布留言 */
    @PostMapping("/add")
    @ResponseBody
    public Result add(String content, HttpSession session) {
        User user = (User) session.getAttribute(Constant.USER_SESSION);
        Message message = new Message();
        message.setUserId(user.getUserId());
        message.setContent(content);
        boolean success = messageService.add(message);
        return success ? Result.success() : Result.error("发布失败");
    }

    /** 删除留言 */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result delete(@PathVariable Long id) {
        boolean success = messageService.delete(id);
        return success ? Result.success() : Result.error("删除失败");
    }
}
