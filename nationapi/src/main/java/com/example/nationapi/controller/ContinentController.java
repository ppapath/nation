package com.example.nationapi.controller;

import com.example.nationapi.model.Continent;
import com.example.nationapi.service.ContinentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/continents")
@CrossOrigin(origins = "*") // allows Angular to call this API
public class ContinentController {

    private final ContinentService service;

    public ContinentController(ContinentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Continent> getAllContinents() {
        return service.getAll();
    }
}
