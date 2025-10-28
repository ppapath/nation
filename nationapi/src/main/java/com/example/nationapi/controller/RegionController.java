package com.example.nationapi.controller;

import com.example.nationapi.model.Region;
import com.example.nationapi.service.RegionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/regions")
@CrossOrigin(origins = "*") // allows Angular to call this API
public class RegionController {

    private final RegionService service;

    public RegionController(RegionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Region> getAllRegions() {
        return service.getAll();
    }

    @GetMapping("/with-continents")
    public List<Region> getAllRegionsWithContinents() {
        return service.getAllWithContinents();
    }
}