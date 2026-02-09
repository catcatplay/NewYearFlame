package com.newyearflame.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {
    @GetMapping({"/", "/b/{id}"})
    public String index(@PathVariable(required = false) String id) {
        return "forward:/index.html";
    }
}
