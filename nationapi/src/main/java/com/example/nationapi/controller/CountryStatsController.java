package com.example.nationapi.controller;

import com.example.nationapi.dto.CountryStatsDto;
import com.example.nationapi.service.CountryStatsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/country-stats")
@CrossOrigin(origins = "*") // allows Angular to call this API
public class CountryStatsController {

    private final CountryStatsService service;

    public CountryStatsController(CountryStatsService service) {
        this.service = service;
    }

    @GetMapping
    public List<CountryStatsDto> getMaxGdpPerPopulationRatio() {
        return service.getMaxGdpPerPopulationRatio();
    }
}