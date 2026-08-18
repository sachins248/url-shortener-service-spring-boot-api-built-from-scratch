package com.sachins248.urlshortener.controller;

import com.sachins248.urlshortener.dto.CreateLinkRequest;
import com.sachins248.urlshortener.dto.CreateLinkResponse;
import com.sachins248.urlshortener.service.UrlShortenerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;

/**
 * HTTP layer for the URL shortener service.
 *
 * Two endpoints:
 * <ul>
 *   <li>{@code POST /links} — accepts a JSON body with the original URL,
 *       creates a mapping, and returns the generated slug and short URL.</li>
 *   <li>{@code GET /{slug}} — looks up the slug and issues a {@code 302 Found}
 *       redirect to the original URL, incrementing the click counter.</li>
 * </ul>
 *
 * Error responses (404 for unknown slugs, 422 for invalid URLs) are handled
 * via a global {@code @ControllerAdvice} added in a later commit.
 */
@RestController
public class UrlShortenerController {

    private final UrlShortenerService service;

    public UrlShortenerController(UrlShortenerService service) {
        this.service = service;
    }

    /**
     * Creates a shortened URL.
     *
     * @param request    JSON body containing the {@code url} field
     * @param httpRequest used to derive the base URL (scheme + host + port)
     * @return 201 Created with the slug, short URL, and original URL in the body
     */
    @PostMapping("/links")
    public ResponseEntity<CreateLinkResponse> createLink(
            @RequestBody CreateLinkRequest request,
            HttpServletRequest httpRequest) {
        throw new UnsupportedOperationException("Not yet implemented — coming in next commit");
    }

    /**
     * Resolves a slug and redirects the caller.
     *
     * @param slug the 7-character Base62 identifier from the request path
     * @return 302 Found with the {@code Location} header set to the original URL
     */
    @GetMapping("/{slug}")
    public ResponseEntity<Void> redirect(@PathVariable String slug) {
        throw new UnsupportedOperationException("Not yet implemented — coming in next commit");
    }
}
