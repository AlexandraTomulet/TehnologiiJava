package com.alexandratomulet.lab2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class MenuStartupRunner implements CommandLineRunner {

    private final CoffeeShopProperties properties;
    private final MenuReader menuReader;

    public MenuStartupRunner(
            CoffeeShopProperties properties,
            MenuReader menuReader) {
        this.properties = properties;
        this.menuReader = menuReader;
    }

    @Override
    public void run(String... args) throws IOException {
        List<String> menu = menuReader.readMenu();

        System.out.println("\n===== COFFEE SITE STARTUP =====");
        System.out.println("Environment: " + properties.getEnvironment());
        System.out.println("Menu file: " + properties.getMenuFile());
        System.out.println("File format: " + properties.getMenuFormat());
        System.out.println("Record count: " + menu.size());
        System.out.println("First products:");

        menu.stream()
                .limit(3)
                .forEach(System.out::println);

        System.out.println("================================\n");
    }
}