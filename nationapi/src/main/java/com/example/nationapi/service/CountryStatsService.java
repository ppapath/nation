package com.example.nationapi.service;

import com.example.nationapi.mapper.CountryStatsMapper;
import com.example.nationapi.dto.CountryStatsDto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CountryStatsService {
    private final CountryStatsMapper mapper;

    public CountryStatsService(CountryStatsMapper mapper) {
        this.mapper = mapper;
    }

    public List<CountryStatsDto> getMaxGdpPerPopulationRatio() {
        return mapper.getMaxGdpPerPopulationRatio();
    }
}