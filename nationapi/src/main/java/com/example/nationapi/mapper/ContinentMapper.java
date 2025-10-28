package com.example.nationapi.mapper;

import com.example.nationapi.model.Continent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ContinentMapper {
    @Select("SELECT * FROM continents")
    List<Continent> findAll();
}
