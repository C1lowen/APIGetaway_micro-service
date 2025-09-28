package com.eugen.apigetaway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/hello")
    public String getString() {
        return "ПОШЕЛ НАХУЙ";
    }

    @GetMapping("/fuck")
    public String getFuck() {
        return "ПОШЕЛ НАХУЙ!";
    }
}
