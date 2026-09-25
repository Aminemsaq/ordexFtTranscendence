package com.ordex.backend.stockmanager;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class controller {
    @GetMapping("/api")
    public String api()
    {
        return "Hi";
    }
}
