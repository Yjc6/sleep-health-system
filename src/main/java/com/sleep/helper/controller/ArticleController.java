package com.sleep.helper.controller;

import com.sleep.helper.common.Result;
import com.sleep.helper.entity.Article;
import com.sleep.helper.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    /** 文章列表页面 */
    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(required = false) String category,
                       @RequestParam(required = false) String keyword) {
        List<Article> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = articleService.search(keyword);
            model.addAttribute("keyword", keyword);
        } else if (category != null && !category.trim().isEmpty()) {
            list = articleService.getByCategory(category);
            model.addAttribute("category", category);
        } else {
            list = articleService.getPublished();
        }
        model.addAttribute("articleList", list);
        return "user/article/list";
    }

    /** 文章详情页面 */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Article article = articleService.getById(id);
        if (article == null) {
            return "redirect:/article/list";
        }
        model.addAttribute("article", article);
        return "user/article/detail";
    }
}
