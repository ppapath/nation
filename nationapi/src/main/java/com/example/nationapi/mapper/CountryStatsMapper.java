package com.example.nationapi.mapper;

import com.example.nationapi.dto.CountryStatsDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface CountryStatsMapper {

    @Select("SELECT c.name, c.country_code3 as countryCode3, cs.year, cs.population, cs.gdp " +
            "FROM country_stats cs " +
            "JOIN countries c ON cs.country_id = c.country_id " +
            "WHERE cs.population > 0 " +
            "AND (cs.country_id, cs.gdp/cs.population) IN ( " +
            "    SELECT cs2.country_id, MAX(cs2.gdp/cs2.population) " +
            "    FROM country_stats cs2 " +
            "    WHERE cs2.population > 0 " +
            "    GROUP BY cs2.country_id " +
            ") " +
            "ORDER BY c.name")
    List<CountryStatsDto> getMaxGdpPerPopulationRatio();
}