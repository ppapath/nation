package com.example.nationapi.service;

import com.example.nationapi.mapper.CountryLanguageMapper;
import com.example.nationapi.model.CountryLanguage;
import com.example.nationapi.dto.CountryLanguageDto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CountryLanguageService {
    private final CountryLanguageMapper mapper;

    public CountryLanguageService(CountryLanguageMapper mapper) {
        this.mapper = mapper;
    }

    public List<CountryLanguage> getAll() {
        return mapper.getAllCountryLanguages();
    }

    public List<CountryLanguage> getAllWithDetails() {
        return mapper.getAllCountryLanguagesWithDetails();
    }

    public List<CountryLanguage> getByCountryId(int countryId) {
        return mapper.getLanguagesByCountryId(countryId);
    }

    public List<CountryLanguage> getByCountryIdWithDetails(int countryId) {
        return mapper.getLanguagesByCountryIdWithDetails(countryId);
    }

    public List<CountryLanguageDto> getAllDto() {
        return mapper.getAllDtoCountryLanguages();
    }

    public List<CountryLanguageDto> getByCountryIdDto(int countryId) {
        return mapper.getLanguagesDtoByCountryId(countryId);
    }
}