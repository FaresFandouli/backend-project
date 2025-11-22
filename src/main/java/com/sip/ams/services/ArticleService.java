package com.sip.ams.services;

import com.sip.ams.entities.Article;

import java.util.List;

public interface ArticleService {
    List<Article> getAllArticles();
    Article getArticleById(Long id);
    Article addArticle(Article article);
    Article updateArticle(Long id, Article article);
    void deleteArticle(Long id);
}
