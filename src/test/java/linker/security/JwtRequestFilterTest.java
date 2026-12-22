package linker.security;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtRequestFilterTest {
    private final JwtRequestFilter filter = new JwtRequestFilter();

    @Test
    void skipsJwtProcessingForArticleReads() {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/articles");
        request.setServletPath("/articles");

        assertTrue(filter.shouldNotFilter(request));
    }

    @Test
    void skipsJwtProcessingForIndividualArticleReads() {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/articles/article-id");
        request.setServletPath("/articles/article-id");

        assertTrue(filter.shouldNotFilter(request));
    }

    @Test
    void stillProcessesJwtForArticleWrites() {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/articles");
        request.setServletPath("/articles");

        assertFalse(filter.shouldNotFilter(request));
    }
}
