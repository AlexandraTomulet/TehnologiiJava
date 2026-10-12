package com.alexandratomulet.lab2;

import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@Profile("dev")
@ConditionalOnExpression(
        "'${app.coffee-shop.menu-format:csv}' == 'txt'"
)
public class TextMenuReader implements MenuReader {

    private final CoffeeShopProperties properties;

    public TextMenuReader(CoffeeShopProperties properties) {
        this.properties = properties;
    }

    @Override
    public List<String> readMenu() throws IOException {
        String fileName = properties.getMenuFile();

        InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(fileName);

        if (input == null) {
            throw new IllegalStateException(
                    "Menu file not found: " + fileName
            );
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8))) {
            return reader.lines()
                    .filter(line -> !line.isBlank())
                    .toList();
        }
    }
}