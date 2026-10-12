
package com.alexandratomulet.lab2;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app.coffee-shop")
public class CoffeeShopProperties {

    private String environment;
    private String menuFile;
    private String menuFormat;

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getMenuFile() {
        return menuFile;
    }

    public void setMenuFile(String menuFile) {
        this.menuFile = menuFile;
    }

    public String getMenuFormat() {
        return menuFormat;
    }

    public void setMenuFormat(String menuFormat) {
        this.menuFormat = menuFormat;
    }
}
