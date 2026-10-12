
package com.alexandratomulet.lab2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${greeting.message}")
    private String greetingMessage;

    @GetMapping("/hello")
    public String hello() {
        return greetingMessage;
    }
}
