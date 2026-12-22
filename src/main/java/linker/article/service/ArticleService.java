package linker.article.service;

import linker.article.model.Article;
import linker.article.model.api.ArticleRequest;
import linker.article.repository.ArticleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    public Article findById(String id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Article not found"));
    }

    public Article create(ArticleRequest request) {
        return articleRepository.save(toArticle(null, request));
    }

    public Article update(String id, ArticleRequest request) {
        Article article = findById(id);
        article.setName(request.name());
        article.setDescription(request.description());
        article.setPrice(request.price());
        article.setImageUrl(request.imageUrl());
        return articleRepository.save(article);
    }

    public void delete(String id) {
        Article article = findById(id);
        articleRepository.delete(article);
    }

    private Article toArticle(String id, ArticleRequest request) {
        return new Article(id, request.name(), request.description(), request.price(), request.imageUrl());
    }
}