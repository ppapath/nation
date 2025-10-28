package com.example.nationapi.controller;

import com.example.nationapi.model.Language;
import com.example.nationapi.service.LanguageService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/languages")
@CrossOrigin(origins = "*") // allows Angular to call this API
public class LanguageController {

    private final LanguageService service;

    public LanguageController(LanguageService service) {
        this.service = service;
    }

    @GetMapping
    public List<Language> getAllLanguages() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Language getLanguageById(@PathVariable int id) {
        return service.getById(id);
    }
}