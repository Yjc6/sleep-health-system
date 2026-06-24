package com.sleep.helper.controller.admin;

import com.sleep.helper.common.Result;
import com.sleep.helper.entity.Music;
import com.sleep.helper.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/music")
public class AdminMusicController {

    @Autowired
    private MusicService musicService;

    /** 音乐列表 */
    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) String keyword) {
        List<Music> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = musicService.search(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            list = musicService.getAll();
        }
        model.addAttribute("musicList", list);
        return "admin/music/list";
    }

    /** 添加页面 */
    @GetMapping("/add")
    public String addPage() {
        return "admin/music/add";
    }

    /** 编辑页面 */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Music music = musicService.getById(id);
        model.addAttribute("music", music);
        return "admin/music/add";
    }

    /** 保存（添加/编辑） */
    @PostMapping("/save")
    @ResponseBody
    public Result save(Music music) {
        boolean success;
        if (music.getMusicId() != null) {
            success = musicService.update(music);
        } else {
            success = musicService.add(music);
        }
        return success ? Result.success() : Result.error("保存失败");
    }

    /** 删除 */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result delete(@PathVariable Long id) {
        boolean success = musicService.delete(id);
        return success ? Result.success() : Result.error("删除失败");
    }
}
