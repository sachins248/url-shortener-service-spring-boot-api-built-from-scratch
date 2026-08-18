package com.sachins248.urlshortener.dto;

/**
 * Response body for {@code POST /links}.
 *
 * Returns the generated slug and the full shortened URL so the caller
 * can use either form without further string construction.
 */
public record CreateLinkResponse(String slug, String shortUrl, String originalUrl) {}
