package com.example.nationapi.service;

import com.example.nationapi.mapper.LanguageMapper;
import com.example.nationapi.model.Language;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LanguageService {
    private final LanguageMapper mapper;

    public LanguageService(LanguageMapper mapper) {
        this.mapper = mapper;
    }

    public List<Language> getAll() {
        return mapper.getAllLanguages();
    }

    public Language getById(int languageId) {
        return mapper.getLanguageById(languageId);
    }
}