package com.example.nationapi.mapper;

import com.example.nationapi.model.CountryLanguage;
import com.example.nationapi.dto.CountryLanguageDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface CountryLanguageMapper {

    @Select("SELECT * FROM country_languages")
    List<CountryLanguage> getAllCountryLanguages();

    @Select("SELECT * FROM country_languages WHERE country_id = #{countryId}")
    List<CountryLanguage> getLanguagesByCountryId(int countryId);

    @Select("SELECT cl.country_id, cl.language_id, cl.official, " +
            "l.language_id as 'language.languageId', l.language as 'language.language' " +
            "FROM country_languages cl " +
            "LEFT JOIN languages l ON cl.language_id = l.language_id")
    List<CountryLanguage> getAllCountryLanguagesWithDetails();

    @Select("SELECT cl.country_id, cl.language_id, cl.official, " +
            "l.language_id as 'language.languageId', l.language as 'language.language' " +
            "FROM country_languages cl " +
            "LEFT JOIN languages l ON cl.language_id = l.language_id " +
            "WHERE cl.country_id = #{countryId}")
    List<CountryLanguage> getLanguagesByCountryIdWithDetails(int countryId);

    // New DTO methods for clean data transfer
    @Select("SELECT c.name as countryName, l.language as languageName, cl.official " +
            "FROM country_languages cl " +
            "JOIN countries c ON cl.country_id = c.country_id " +
            "JOIN languages l ON cl.language_id = l.language_id " +
            "ORDER BY c.name, l.language")
    List<CountryLanguageDto> getAllDtoCountryLanguages();

    @Select("SELECT c.name as countryName, l.language as languageName, cl.official " +
            "FROM country_languages cl " +
            "JOIN countries c ON cl.country_id = c.country_id " +
            "JOIN languages l ON cl.language_id = l.language_id " +
            "WHERE cl.country_id = #{countryId} " +
            "ORDER BY l.language")
    List<CountryLanguageDto> getLanguagesDtoByCountryId(int countryId);
}