package com.example.nationapi.mapper;

import com.example.nationapi.model.Region;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface RegionMapper {

    @Select("SELECT * FROM regions")
    List<Region> getAllRegions();

    @Select("SELECT r.region_id, r.name, r.continent_id, " +
            "c.continent_id as 'continent.continentId', c.name as 'continent.name' " +
            "FROM regions r " +
            "LEFT JOIN continents c ON r.continent_id = c.continent_id")
    List<Region> getAllRegionsWithContinents();
}