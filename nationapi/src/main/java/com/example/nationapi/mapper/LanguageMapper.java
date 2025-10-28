package com.example.nationapi.mapper;

import com.example.nationapi.model.Language;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface LanguageMapper {

    @Select("SELECT * FROM languages")
    List<Language> getAllLanguages();

    @Select("SELECT * FROM languages WHERE language_id = #{languageId}")
    Language getLanguageById(int languageId);
}