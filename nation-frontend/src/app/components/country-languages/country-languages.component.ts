import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, ActivatedRoute } from '@angular/router';
import { CountryLanguageDto } from '../../models/country-language-dto.interface';
import { LanguagesService } from '../../services/languages.service';

@Component({
  selector: 'app-languages',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './country-languages.component.html',
  styleUrls: ['./country-languages.component.css']
})
export class LanguagesComponent implements OnInit {
  languages: CountryLanguageDto[] = [];
  loading = true;
  error: string | null = null;
  countryId: number | null = null;
  countryName: string = '';

  constructor(
    private languagesService: LanguagesService,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const countryIdParam = params.get('countryId');
      if (countryIdParam) {
        this.countryId = parseInt(countryIdParam, 10);
        this.loadLanguages();
      }
    });
  }

  loadLanguages(): void {
    if (!this.countryId) return;
    
    this.loading = true;
    this.error = null;

    this.languagesService.getLanguagesByCountryIdDto(this.countryId).subscribe({
      next: (languages) => {
        this.languages = languages.sort((a, b) => a.languageName.localeCompare(b.languageName));
        // Set country name from first result (they all have same country name)
        if (languages.length > 0) {
          this.countryName = languages[0].countryName;
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load languages. Please try again later.';
        this.loading = false;
        console.error('Error loading languages:', err);
      }
    });
  }

  trackByLanguageName(index: number, language: CountryLanguageDto): string {
    return language.languageName;
  }
}
