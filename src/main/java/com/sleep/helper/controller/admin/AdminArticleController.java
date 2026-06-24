package com.sleep.helper.controller.admin;

import com.sleep.helper.common.Result;
import com.sleep.helper.entity.Article;
import com.sleep.helper.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/article")
public class AdminArticleController {

    @Autowired
    private ArticleService articleService;

    /** 文章列表 */
    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) String keyword) {
        List<Article> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = articleService.search(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            list = articleService.getAll();
        }
        model.addAttribute("articleList", list);
        return "admin/article/list";
    }

    /** 添加页面 */
    @GetMapping("/add")
    public String addPage() {
        return "admin/article/add";
    }

    /** 编辑页面 */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Article article = articleService.getById(id);
        model.addAttribute("article", article);
        return "admin/article/add";
    }

    /** 保存 */
    @PostMapping("/save")
    @ResponseBody
    public Result save(Article article) {
        boolean success;
        if (article.getArticleId() != null) {
            success = articleService.update(article);
        } else {
            success = articleService.add(article);
        }
        return success ? Result.success() : Result.error("保存失败");
    }

    /** 删除 */
    @PostMapping("/delete/{id}")
    @ResponseBody
    public Result delete(@PathVariable Long id) {
        boolean success = articleService.delete(id);
        return success ? Result.success() : Result.error("删除失败");
    }
}
