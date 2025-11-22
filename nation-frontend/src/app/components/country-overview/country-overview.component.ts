import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-country-overview',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './country-overview.component.html',
  styleUrls: ['./country-overview.component.css']
})
export class CountryOverviewComponent {

  constructor() { }

  // Mock data properties (for future implementation)
  regions: string[] = [
    'Western Europe',
    'Eastern Europe', 
    'North America',
    'South America',
    'Asia',
    'Africa',
    'Oceania',
    'Middle East'
  ];

  mockCountryData = [
    {
      continent: 'Europe',
      region: 'Western Europe',
      country: 'Germany',
      year: 2023,
      population: 83294633,
      gdp: 4259934911821
    },
    {
      continent: 'Europe',
      region: 'Western Europe', 
      country: 'France',
      year: 2023,
      population: 68051000,
      gdp: 2940428710072
    },
    {
      continent: 'Europe',
      region: 'Western Europe',
      country: 'United Kingdom', 
      year: 2023,
      population: 67736802,
      gdp: 3131378048651
    },
    {
      continent: 'North America',
      region: 'North America',
      country: 'United States',
      year: 2023,
      population: 331893745,
      gdp: 25462700000000
    },
    {
      continent: 'North America',
      region: 'North America',
      country: 'Canada',
      year: 2023,
      population: 38388419,
      gdp: 2139840000000
    },
    {
      continent: 'Asia',
      region: 'Eastern Asia',
      country: 'China',
      year: 2023,
      population: 1412175000,
      gdp: 17734062645371
    },
    {
      continent: 'Asia',
      region: 'Eastern Asia',
      country: 'Japan',
      year: 2023,
      population: 125584838,
      gdp: 4940877780755
    },
    {
      continent: 'Asia',
      region: 'Southern Asia',
      country: 'India',
      year: 2023,
      population: 1380004385,
      gdp: 3385090000000
    },
    {
      continent: 'South America',
      region: 'South America',
      country: 'Brazil',
      year: 2023,
      population: 215313498,
      gdp: 2055505502225
    },
    {
      continent: 'South America',
      region: 'South America',
      country: 'Argentina',
      year: 2023,
      population: 45376763,
      gdp: 487227000000
    },
    {
      continent: 'Africa',
      region: 'Northern Africa',
      country: 'Egypt',
      year: 2023,
      population: 104258327,
      gdp: 469090000000
    },
    {
      continent: 'Africa',
      region: 'Western Africa',
      country: 'Nigeria',
      year: 2023,
      population: 218541212,
      gdp: 440777000000
    },
    {
      continent: 'Oceania',
      region: 'Australia and New Zealand',
      country: 'Australia',
      year: 2023,
      population: 25687041,
      gdp: 1552667000000
    },
    {
      continent: 'Europe',
      region: 'Eastern Europe',
      country: 'Russia',
      year: 2023,
      population: 145912025,
      gdp: 2240422000000
    },
    {
      continent: 'Asia',
      region: 'Western Asia',
      country: 'Saudi Arabia',
      year: 2023,
      population: 35013414,
      gdp: 833541000000
    }
  ];

  // Filter properties (for future implementation)
  selectedRegion = '';
  yearFrom: number | null = null;
  yearTo: number | null = null;
  currentPage = 1;
  pageSize = 15;
  totalItems = 195; // Mock total count

  // Methods for future implementation
  onRegionChange(region: string): void {
    this.selectedRegion = region;
    // TODO: Implement filtering logic
  }

  onYearFromChange(year: number): void {
    this.yearFrom = year;
    // TODO: Implement filtering logic
  }

  onYearToChange(year: number): void {
    this.yearTo = year;
    // TODO: Implement filtering logic
  }

  applyFilters(): void {
    // TODO: Implement filter application logic
    console.log('Applying filters:', {
      region: this.selectedRegion,
      yearFrom: this.yearFrom,
      yearTo: this.yearTo
    });
  }

  resetFilters(): void {
    // TODO: Implement filter reset logic
    this.selectedRegion = '';
    this.yearFrom = null;
    this.yearTo = null;
    console.log('Filters reset');
  }

  onSortColumn(column: string): void {
    // TODO: Implement sorting logic
    console.log('Sorting by:', column);
  }

  onPageChange(page: number): void {
    this.currentPage = page;
    // TODO: Implement pagination logic
  }

  onPageSizeChange(size: number): void {
    this.pageSize = size;
    this.currentPage = 1;
    // TODO: Implement page size change logic
  }

  // Utility methods for display formatting
  formatNumber(value: number): string {
    return value.toLocaleString();
  }

  formatCurrency(value: number): string {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD',
      notation: 'compact',
      maximumFractionDigits: 1
    }).format(value);
  }
}