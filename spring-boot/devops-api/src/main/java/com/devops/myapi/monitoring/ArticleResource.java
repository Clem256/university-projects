package com.devops.myapi.monitoring;

import com.devops.Article;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/articles")
public class ArticleResource {

    private static final Logger logger = LoggerFactory.getLogger(ArticleResource.class);

    private List<Article> articles;

    @PostConstruct
    public void init() {
        articles = new ArrayList<>();
        Article article = new Article();
        article.setId((int) new Date().getTime());
        article.setName("Process");

        articles.add(article);
        logger.info("Article initialized: {}", article.getName());
    }

    @GetMapping()
    public ResponseEntity<List<Article>> articles() {
        logger.info(" liste article ");
        return new ResponseEntity<List<Article>>(articles, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<Article> article(@PathVariable("id") int id) {
        logger.info(" article ");
        Article art = articles.stream().filter(article -> id == article.getId())
                .findAny()
                .orElse(null);
        return new ResponseEntity<Article>(art, HttpStatus.OK);
    }

    @GetMapping("{id}/{name}")
    public ResponseEntity<Article> getArticleByIdByName(@PathVariable("id") int id,@PathVariable("name") String name) {
        logger.info(" article ");
        Article art = articles.stream().filter(article -> id == article.getId() && name.equals(article.getName()))
                .findAny()
                .orElse(null);
        return new ResponseEntity<Article>(art, HttpStatus.OK);
    }

    @GetMapping("/unauthorized")
    public ResponseEntity<String> unauthorized() {
        logger.info("Erreur 401.");
        return new ResponseEntity<>("Erreur, accès non autorisé", HttpStatus.UNAUTHORIZED);
    }

    @GetMapping("/serveur-error")
    public ResponseEntity<String> serverError() {
        logger.info("Erreur du serveur (500)");
        return new ResponseEntity<>("Erreur de serveur", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Article> addArticle(@RequestBody Article article) {
        logger.info(" list article ");
        article.setId((int)new Date().getTime());
        articles.add(article);
        return new ResponseEntity<Article>(article, HttpStatus.OK);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Article> updateArticle(@RequestBody Article article) {
        logger.info(" list article ");
        Article art = articles.stream().filter(myArticle -> article.getId() == myArticle.getId())
                .findAny()
                .orElse(null);
        if (art!=null)
        {
            art.setName(article.getName());
            art.setDescription(article.getDescription());
        }
        return new ResponseEntity<Article>(article, HttpStatus.OK);
    }
}
