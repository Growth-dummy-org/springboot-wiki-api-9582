package com.growthdummy.demo;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wikis")
public class WikiController {

    private final WikiService service;

    public WikiController(WikiService service) {
        this.service = service;
    }

    @GetMapping
    public List<Wiki> list() {
        return service.findAll();
    }

    @PostMapping
    public Wiki create(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        // potential NullPointerException if "name" is absent (smell)
        return service.create(name.trim());
    }
}
