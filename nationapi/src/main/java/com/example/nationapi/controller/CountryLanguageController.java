package com.example.nationapi.controller;

import com.example.nationapi.dto.CountryLanguageDto;
import com.example.nationapi.service.CountryLanguageService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/country-languages")
@CrossOrigin(origins = "*") // allows Angular to call this API
public class CountryLanguageController {

    private final CountryLanguageService service;

    public CountryLanguageController(CountryLanguageService service) {
        this.service = service;
    }

    @GetMapping
    public List<CountryLanguageDto> getAllCountryLanguages() {
        return service.getAllDto();  // Now returns clean DTO with country names
    }

    @GetMapping("/country/{countryId}")
    public List<CountryLanguageDto> getLanguagesByCountryId(@PathVariable int countryId) {
        return service.getByCountryIdDto(countryId);  // Now returns clean DTO with country names
    }
}