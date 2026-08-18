package com.sachins248.urlshortener.repository;

import com.sachins248.urlshortener.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Spring Data JPA repository for {@link UrlMapping} entities.
 *
 * Derives standard CRUD from JpaRepository and adds:
 * - slug lookup used on every redirect
 * - atomic click-count increment that avoids a read-modify-write race
 */
@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {

    /**
     * Finds the mapping for the given slug.
     *
     * @param slug the Base62 identifier, e.g. "aB3xYz9"
     * @return the mapping if it exists
     */
    Optional<UrlMapping> findBySlug(String slug);

    /**
     * Checks whether a slug is already taken — used during collision retry.
     *
     * @param slug the candidate slug
     * @return true if a row with this slug already exists
     */
    boolean existsBySlug(String slug);

    /**
     * Atomically increments the click counter for a slug.
     *
     * Runs a single UPDATE rather than a read-then-save cycle,
     * so concurrent redirects do not overwrite each other's counts.
     *
     * @param slug the slug whose counter should be incremented
     */
    @Modifying
    @Query("UPDATE UrlMapping u SET u.clickCount = u.clickCount + 1 WHERE u.slug = :slug")
    void incrementClickCount(@Param("slug") String slug);
}
