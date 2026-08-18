package com.sachins248.urlshortener.dto;

/**
 * Request body for {@code POST /links}.
 *
 * Contains the original URL the caller wants to shorten.
 * Validation (non-blank, valid URL format) is applied in the service layer.
 */
public record CreateLinkRequest(String url) {}
