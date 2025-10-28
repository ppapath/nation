package com.example.nationapi.service;

import com.example.nationapi.mapper.CountryMapper;
import com.example.nationapi.model.Country;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CountryService {
    private final CountryMapper mapper;

    public CountryService(CountryMapper mapper) {
        this.mapper = mapper;
    }

    public List<Country> getAll() {
        return mapper.getAllCountries();
    }
}
