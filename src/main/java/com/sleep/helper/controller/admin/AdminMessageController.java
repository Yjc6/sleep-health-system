package com.sleep.helper.controller.admin;

import com.sleep.helper.common.Result;
import com.sleep.helper.entity.Message;
import com.sleep.helper.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/message")
public class AdminMessageController {

    @Autowired
    private MessageService messageService;

    /** 留言列表 */
    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) String keyword) {
        List<Message> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = messageService.search(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            list = messageService.getAll();
        }
        model.addAttribute("messageList", list);
        return "admin/message/list";
    }

    /** 回复留言 */
    @PostMapping("/reply")
    @ResponseBody
    public Result reply(@RequestParam Long msgId, @RequestParam String reply) {
        boolean success = messageService.reply(msgId, reply);
        return success ? Result.success() : Result.error("回复失败");
    }

    /** 删除留言 */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result delete(@PathVariable Long id) {
        boolean success = messageService.delete(id);
        return success ? Result.success() : Result.error("删除失败");
    }
}
