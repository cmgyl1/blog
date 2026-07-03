package com.blog.controller;

import com.blog.model.Article;
import com.blog.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/")
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {
        this.service = service;
    }

    // 首页 - 文章列表
    @GetMapping
    public String index(@RequestParam(required = false) String category, Model model) {
        if (category != null && !category.isEmpty()) {
            model.addAttribute("articles", service.findByCategory(category));
            model.addAttribute("currentCategory", category);
        } else {
            model.addAttribute("articles", service.findAll());
        }
        model.addAttribute("categories", service.findAllCategories());
        return "index";
    }

    // 文章详情
    @GetMapping("/article/{id}")
    public String view(@PathVariable Long id, Model model) {
        Optional<Article> article = service.findById(id);
        if (article.isEmpty()) return "redirect:/";
        model.addAttribute("article", article.get());
        model.addAttribute("categories", service.findAllCategories());
        return "article";
    }

    // 新建文章页面
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("article", new Article());
        model.addAttribute("categories", service.findAllCategories());
        return "edit";
    }

    // 编辑文章页面
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Article> article = service.findById(id);
        if (article.isEmpty()) return "redirect:/";
        model.addAttribute("article", article.get());
        model.addAttribute("categories", service.findAllCategories());
        return "edit";
    }

    // 保存文章
    @PostMapping("/save")
    public String save(@ModelAttribute Article article) {
        service.save(article);
        return "redirect:/";
    }

    // 删除文章
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }
}
