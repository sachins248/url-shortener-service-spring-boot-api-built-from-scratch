package com.sachins248.urlshortener.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * Persistent record of a shortened URL.
 *
 * Each row maps a unique Base62 slug to an original URL.
 * The click_count column is incremented on every successful redirect;
 * updates go through a checked UPDATE to avoid a read-modify-write race.
 */
@Entity
@Table(name = "url_mappings")
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** The generated 7-character Base62 identifier (unique, never null). */
    @Column(nullable = false, unique = true, length = 10)
    private String slug;

    /** The destination URL that this slug resolves to. */
    @Column(nullable = false, length = 2048)
    private String originalUrl;

    /** UTC timestamp when this mapping was created. */
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    /** Number of times this slug has been resolved. */
    @Column(nullable = false)
    private long clickCount = 0;

    protected UrlMapping() {
        // JPA no-arg constructor
    }

    public UrlMapping(String slug, String originalUrl) {
        this.slug = slug;
        this.originalUrl = originalUrl;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }

    public String getSlug() { return slug; }

    public String getOriginalUrl() { return originalUrl; }

    public Instant getCreatedAt() { return createdAt; }

    public long getClickCount() { return clickCount; }

    public void incrementClickCount() { this.clickCount++; }
}
