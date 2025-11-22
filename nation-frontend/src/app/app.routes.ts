import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { CountriesComponent } from './components/countries/countries.component';
import { LanguagesComponent } from './components/country-languages/country-languages.component';
import { CountryStatsComponent } from './components/country-stats/country-stats.component';
import { CountryOverviewComponent } from './components/country-overview/country-overview.component';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'countries', component: CountriesComponent },
  { path: 'country-statistics', component: CountryStatsComponent },
  { path: 'country-overview', component: CountryOverviewComponent },
  { path: 'country/:countryId', component: LanguagesComponent },
  { path: '**', redirectTo: '' }
];