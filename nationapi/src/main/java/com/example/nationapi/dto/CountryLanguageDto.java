package com.example.nationapi.dto;

public class CountryLanguageDto {
    private String countryName;
    private String languageName;
    private boolean official;

    public CountryLanguageDto() {
    }

    public CountryLanguageDto(String countryName, String languageName, boolean official) {
        this.countryName = countryName;
        this.languageName = languageName;
        this.official = official;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getLanguageName() {
        return languageName;
    }

    public void setLanguageName(String languageName) {
        this.languageName = languageName;
    }

    public boolean isOfficial() {
        return official;
    }

    public void setOfficial(boolean official) {
        this.official = official;
    }
}