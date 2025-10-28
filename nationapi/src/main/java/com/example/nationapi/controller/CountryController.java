package com.example.nationapi.controller;

import com.example.nationapi.model.Country;
import com.example.nationapi.service.CountryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/countries")
@CrossOrigin(origins = "*") // allows Angular to call this API
public class CountryController {

    private final CountryService service;

    public CountryController(CountryService service) {
        this.service = service;
    }

    @GetMapping
    public List<Country> getAllCountries() {
        return service.getAll();
    }
}
