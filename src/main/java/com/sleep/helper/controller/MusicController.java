package com.sleep.helper.controller;

import com.sleep.helper.common.Result;
import com.sleep.helper.entity.Music;
import com.sleep.helper.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/music")
public class MusicController {

    @Autowired
    private MusicService musicService;

    /** 音乐列表页面 */
    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(required = false) String category,
                       @RequestParam(required = false) String keyword) {
        List<Music> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = musicService.search(keyword);
            model.addAttribute("keyword", keyword);
        } else if (category != null && !category.trim().isEmpty()) {
            list = musicService.getByCategory(category);
            model.addAttribute("category", category);
        } else {
            list = musicService.getAll();
        }
        model.addAttribute("musicList", list);
        return "user/music/list";
    }

    /** 获取音乐详情 */
    @GetMapping("/detail/{id}")
    @ResponseBody
    public Result detail(@PathVariable Long id) {
        Music music = musicService.getById(id);
        if (music != null) {
            musicService.incrementPlayCount(id);
            return Result.success(music);
        }
        return Result.error("音乐不存在");
    }
}
