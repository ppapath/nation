package com.example.nationapi.mapper;

import com.example.nationapi.model.Country;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface CountryMapper {

    @Select("SELECT * FROM countries")
    List<Country> getAllCountries();
}
