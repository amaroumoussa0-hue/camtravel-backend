package com.camtravel.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class TestController {

    @PostMapping("/json")
    public String test(@RequestBody Map<String, Object> body) {
        return "OK " + body;
    }
}
