package com.example.nationapi.model;

import java.math.BigDecimal;

public class CountryStats {

    private int countryId;
    
    private int year;
    
    private Integer population;
    
    private BigDecimal gdp;

    public CountryStats() {
    }

    public CountryStats(int countryId, int year, Integer population, BigDecimal gdp) {
        this.countryId = countryId;
        this.year = year;
        this.population = population;
        this.gdp = gdp;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Integer getPopulation() {
        return population;
    }

    public void setPopulation(Integer population) {
        this.population = population;
    }

    public BigDecimal getGdp() {
        return gdp;
    }

    public void setGdp(BigDecimal gdp) {
        this.gdp = gdp;
    }
}