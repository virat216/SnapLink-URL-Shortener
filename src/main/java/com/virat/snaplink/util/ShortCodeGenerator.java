package com.virat.snaplink.util;

import com.virat.snaplink.repository.ShortUrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
@RequiredArgsConstructor
public class ShortCodeGenerator {

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private final SecureRandom random = new SecureRandom();

    @Value("${app.short-code-length}")
    private int shortCodeLength;

    private final ShortUrlRepository shortUrlRepository;

    public String generateShortCode() {

        StringBuilder shortCode = new StringBuilder(shortCodeLength);

        for (int i = 0; i < shortCodeLength; i++) {

            int index = random.nextInt(CHARACTERS.length());

            shortCode.append(CHARACTERS.charAt(index));
        }

        return shortCode.toString();
    }

    public String generateUniqueShortCode() {

        String shortCode;

        do {
            shortCode = generateShortCode();
        } while (shortUrlRepository.existsByShortCode(shortCode));

        return shortCode;
    }
}