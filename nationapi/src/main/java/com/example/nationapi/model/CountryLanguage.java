package com.example.nationapi.model;

public class CountryLanguage {

    private int countryId;

    private int languageId;

    private boolean official;

    public CountryLanguage() {
        
    }

    public CountryLanguage(int countryId, int languageId, boolean official) {
        this.countryId = countryId;
        this.languageId = languageId;
        this.official = official;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public int getLanguageId() {
        return languageId;
    }

    public void setLanguageId(int languageId) {
        this.languageId = languageId;
    }

    public boolean isOfficial() {
        return official;
    }

    public void setOfficial(boolean official) {
        this.official = official;
    }
}