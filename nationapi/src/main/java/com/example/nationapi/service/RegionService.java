package com.example.nationapi.service;

import com.example.nationapi.mapper.RegionMapper;
import com.example.nationapi.model.Region;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RegionService {
    private final RegionMapper mapper;

    public RegionService(RegionMapper mapper) {
        this.mapper = mapper;
    }

    public List<Region> getAll() {
        return mapper.getAllRegions();
    }

    public List<Region> getAllWithContinents() {
        return mapper.getAllRegionsWithContinents();
    }
}