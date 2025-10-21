package org.example.service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class hellowordcontroller {
@RequestMapping("/")
    public String index()
    {

        return "index.html";
    }

    @RequestMapping("/about")
    public String about()
    {

        return "about.html";
    }
}
