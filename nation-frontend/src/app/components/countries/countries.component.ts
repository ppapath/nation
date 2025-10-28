import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { CountriesService } from '../../services/countries.service';
import { Country } from '../../models/country.interface';

@Component({
  selector: 'app-countries',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './countries.component.html',
  styleUrls: ['./countries.component.css']
})
export class CountriesComponent implements OnInit {
  countries: Country[] = [];
  loading = true;
  error: string | null = null;

  constructor(private countriesService: CountriesService) {}

  ngOnInit(): void {
    this.loadCountries();
  }

  loadCountries(): void {
    this.loading = true;
    this.error = null;
    
    this.countriesService.getAllCountries().subscribe({
      next: (countries) => {
        this.countries = countries.sort((a, b) => a.name.localeCompare(b.name));
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load countries. Please try again later.';
        this.loading = false;
        console.error('Error loading countries:', err);
      }
    });
  }

  formatArea(area: number): string {
    return area?.toLocaleString() + ' km²' || 'N/A';
  }

  trackByCountryCode(index: number, country: Country): string {
    return country.countryCode2;
  }
}