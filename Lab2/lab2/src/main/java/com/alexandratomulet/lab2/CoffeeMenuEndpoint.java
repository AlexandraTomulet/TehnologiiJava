package com.alexandratomulet.lab2;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
@Endpoint(id = "coffee-menu")
public class CoffeeMenuEndpoint {

    private final CoffeeShopProperties properties;
    private final MenuReader menuReader;

    public CoffeeMenuEndpoint(
            CoffeeShopProperties properties,
            MenuReader menuReader) {
        this.properties = properties;
        this.menuReader = menuReader;
    }

    @ReadOperation
    public Map<String, Object> getMenuDetails() throws IOException {
        List<String> menu = menuReader.readMenu();

        Map<String, Object> details = new LinkedHashMap<>();
        details.put("environment", properties.getEnvironment());
        details.put("fileName", properties.getMenuFile());
        details.put("format", properties.getMenuFormat());
        details.put("recordCount", menu.size());

        return details;
    }
}