package com.sachins248.urlshortener.util;

import java.security.SecureRandom;

/**
 * Generates URL-safe Base62 slugs from cryptographically random bytes.
 *
 * Alphabet: {@code 0-9 a-z A-Z} (62 characters). At 7 characters,
 * the keyspace is 62^7 ≈ 3.5 trillion slugs — enough headroom that
 * collisions from random generation are extremely unlikely in practice.
 * The service layer retries generation on the rare collision.
 */
public final class Base62Slug {

    /** Characters used in slug generation: digits, lowercase, uppercase. */
    static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /** Default slug length — 7 characters, ~3.5 trillion unique values. */
    public static final int DEFAULT_LENGTH = 7;

    private static final SecureRandom RANDOM = new SecureRandom();

    private Base62Slug() {
        // static utility class
    }

    /**
     * Generates a random slug of {@link #DEFAULT_LENGTH} characters.
     *
     * @return a 7-character Base62 string, e.g. {@code "aB3xYz9"}
     */
    public static String generate() {
        return generate(DEFAULT_LENGTH);
    }

    /**
     * Generates a random slug of the specified length.
     *
     * Each character is chosen independently with uniform probability
     * from the 62-character alphabet using {@link SecureRandom}.
     *
     * @param length number of characters; must be positive
     * @return a Base62 slug of the requested length
     * @throws IllegalArgumentException if length is less than 1
     */
    public static String generate(int length) {
        if (length < 1) {
            throw new IllegalArgumentException("Slug length must be at least 1, got: " + length);
        }
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }
}
