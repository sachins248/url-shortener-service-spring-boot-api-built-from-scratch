package com.sachins248.urlshortener.service;

import com.sachins248.urlshortener.dto.CreateLinkRequest;
import com.sachins248.urlshortener.dto.CreateLinkResponse;
import com.sachins248.urlshortener.model.UrlMapping;
import com.sachins248.urlshortener.repository.UrlMappingRepository;
import com.sachins248.urlshortener.util.Base62Slug;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Business logic for creating and resolving shortened URLs.
 *
 * Slug generation retries on collision (up to {@link #MAX_RETRIES} attempts)
 * before throwing. Resolution increments the click counter atomically
 * via a single UPDATE query — no read-modify-write cycle.
 */
@Service
public class UrlShortenerService {

    static final int MAX_RETRIES = 5;

    private final UrlMappingRepository repository;

    public UrlShortenerService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    /**
     * Creates a new shortened URL entry and persists it.
     *
     * Generates a 7-character Base62 slug, retrying up to {@link #MAX_RETRIES}
     * times on slug collision before giving up. The caller supplies the base URL
     * (e.g. {@code https://sho.rt}) so this method stays environment-agnostic.
     *
     * @param request   the incoming request containing the original URL
     * @param baseUrl   the scheme+host prefix of the running service, e.g. {@code https://sho.rt}
     * @return          a response with the slug and the full shortened URL
     * @throws IllegalStateException if a unique slug cannot be generated after retries
     */
    @Transactional
    public CreateLinkResponse shorten(CreateLinkRequest request, String baseUrl) {
        throw new UnsupportedOperationException("Not yet implemented — coming in next commit");
    }

    /**
     * Resolves a slug to its original URL and increments the click counter.
     *
     * The click count is updated atomically in the database so concurrent
     * requests do not lose counts.
     *
     * @param slug the Base62 slug from the request path
     * @return the original URL to redirect to
     * @throws jakarta.persistence.EntityNotFoundException if the slug does not exist
     */
    @Transactional
    public String resolve(String slug) {
        throw new UnsupportedOperationException("Not yet implemented — coming in next commit");
    }

    /**
     * Attempts to generate a slug that does not already exist in the database.
     *
     * @return a unique slug
     * @throws IllegalStateException if {@link #MAX_RETRIES} consecutive candidates all collide
     */
    private String generateUniqueSlug() {
        for (int attempt = 0; attempt < MAX_RETRIES; attempt++) {
            String candidate = Base62Slug.generate();
            if (!repository.existsBySlug(candidate)) {
                return candidate;
            }
        }
        throw new IllegalStateException("Could not generate a unique slug after " + MAX_RETRIES + " attempts");
    }
}
