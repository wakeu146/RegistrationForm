package com.user.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String index() {
        return "forward:/A FullStack_Registration_Form/Registration_Form.html";
    }
    
    @GetMapping("/home")
    public String home() {
        return "forward:/A FullStack_Registration_Form/Home.html";
    }
}

