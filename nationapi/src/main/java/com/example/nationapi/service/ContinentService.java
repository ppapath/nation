package com.example.nationapi.service;

import com.example.nationapi.mapper.ContinentMapper;
import com.example.nationapi.model.Continent;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContinentService {
    private final ContinentMapper mapper;

    public ContinentService(ContinentMapper mapper) {
        this.mapper = mapper;
    }

    public List<Continent> getAll() {
        return mapper.findAll();
    }
}
