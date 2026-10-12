package com.alexandratomulet.lab2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
public class MenuController {

    private final MenuReader menuReader;

    public MenuController(MenuReader menuReader) {
        this.menuReader = menuReader;
    }

    @GetMapping("/menu")
    public List<String> getMenu() throws IOException {
        return menuReader.readMenu();
    }
}