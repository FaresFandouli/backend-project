package com.sip.ams.services;

import com.sip.ams.entities.Article;
import com.sip.ams.repositories.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ArticelServiceImp implements ArticleService{

    @Autowired
    private ArticleRepository articleRepository;
    @Override
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    @Override
    public Article getArticleById(Long id) {
        return articleRepository.findById(id).orElse(null);
    }

    @Override
    public Article addArticle(Article article) {
        return articleRepository.save(article);
    }

    @Override
    public Article updateArticle(Long id, Article article) {
        Article existing = articleRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setLibelle(article.getLibelle());
            existing.setPrix(article.getPrix());
            existing.setProvider(article.getProvider());
            return articleRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }
}
