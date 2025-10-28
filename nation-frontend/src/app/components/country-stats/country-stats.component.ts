import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { CountryStats } from '../../models/country-stats.interface';
import { CountryStatsService } from '../../services/country-stats.service';

@Component({
  selector: 'app-country-stats',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './country-stats.component.html',
  styleUrls: ['./country-stats.component.css']
})
export class CountryStatsComponent implements OnInit {
  countryStats: CountryStats[] = [];
  loading = true;
  error: string | null = null;

  constructor(private countryStatsService: CountryStatsService) {}

  ngOnInit(): void {
    this.loadCountryStats();
  }

  loadCountryStats(): void {
    this.loading = true;
    this.error = null;

    this.countryStatsService.getAllCountryStats().subscribe({
      next: (stats) => {
        // Group by country and find the one with maximum GDP per population ratio
        this.countryStats = this.getMaxGdpPerPopulationByCountry(stats);
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load country statistics. Please try again later.';
        this.loading = false;
        console.error('Error loading country stats:', err);
      }
    });
  }

  private getMaxGdpPerPopulationByCountry(stats: CountryStats[]): CountryStats[] {
    const countryMap = new Map<string, CountryStats>();
    
    stats.forEach(stat => {
      const gdpPerPopulation = stat.gdp / stat.population;
      const key = stat.name; // Group by country name
      
      if (!countryMap.has(key) || 
          (stat.gdp / stat.population) > (countryMap.get(key)!.gdp / countryMap.get(key)!.population)) {
        countryMap.set(key, stat);
      }
    });
    
    return Array.from(countryMap.values())
      .sort((a, b) => a.name.localeCompare(b.name));
  }

  getGdpPerPopulation(stat: CountryStats): number {
    return stat.gdp / stat.population;
  }

  formatNumber(num: number): string {
    return num.toLocaleString();
  }

  formatCurrency(amount: number): string {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD'
    }).format(amount);
  }

  formatGdpPerPopulation(stat: CountryStats): string {
    const ratio = this.getGdpPerPopulation(stat);
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD'
    }).format(ratio);
  }

  trackByCountryName(index: number, stat: CountryStats): string {
    return stat.name;
  }
}