package linker.article.service;

import linker.article.model.Article;
import linker.article.model.api.ArticleRequest;
import linker.article.repository.ArticleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {
    @Mock
    private ArticleRepository articleRepository;

    private ArticleService articleService;

    @BeforeEach
    void setUp() {
        articleService = new ArticleService(articleRepository);
    }

    @Test
    void createPersistsArticleDetailsWithoutServerSideTotals() {
        ArticleRequest request = new ArticleRequest("Basket", "Woven", new BigDecimal("12.50"), "image.png");
        when(articleRepository.save(org.mockito.ArgumentMatchers.any(Article.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Article created = articleService.create(request);

        assertEquals("Basket", created.getName());
        assertEquals(new BigDecimal("12.50"), created.getPrice());
        assertEquals("image.png", created.getImageUrl());
        verify(articleRepository).save(org.mockito.ArgumentMatchers.any(Article.class));
    }

    @Test
    void findAllReturnsCatalogArticles() {
        List<Article> articles = List.of(new Article("id", "Basket", "Woven", new BigDecimal("12.50"), null));
        when(articleRepository.findAll()).thenReturn(articles);

        assertEquals(articles, articleService.findAll());
    }

    @Test
    void updateChangesStoredArticle() {
        Article article = new Article("id", "Old", "Old description", new BigDecimal("5.00"), null);
        when(articleRepository.findById("id")).thenReturn(Optional.of(article));
        when(articleRepository.save(article)).thenReturn(article);

        Article updated = articleService.update("id", new ArticleRequest("New", "Updated", new BigDecimal("8.00"), null));

        assertEquals("New", updated.getName());
        assertEquals("Updated", updated.getDescription());
        assertEquals(new BigDecimal("8.00"), updated.getPrice());
    }

    @Test
    void missingArticleReturnsNotFound() {
        when(articleRepository.findById("missing")).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> articleService.findById("missing")
        );

        assertEquals(404, exception.getStatusCode().value());
    }

    @Test
    void deleteRemovesArticle() {
        Article article = new Article("id", "Basket", "Woven", new BigDecimal("12.50"), null);
        when(articleRepository.findById("id")).thenReturn(Optional.of(article));

        articleService.delete("id");

        verify(articleRepository).delete(article);
    }
}