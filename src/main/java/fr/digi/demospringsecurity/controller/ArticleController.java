package fr.digi.demospringsecurity.controller;

import fr.digi.demospringsecurity.entity.Article;
import fr.digi.demospringsecurity.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleRepository articleRepository;

    @PostMapping("/new")
    public String registerArticle(@ModelAttribute Article article, Authentication authentication) throws Exception {
        String username = ((UserDetails) authentication.getPrincipal()).getUsername();
        articleRepository.save(new Article(article.getTitre(), article.getContenu(), username));
        return "Article créé";
    }

    @GetMapping("/list")
    public String getAllArticles() {
        List<Article> articles = articleRepository.findAll();
        return articles.toString();
    }
}