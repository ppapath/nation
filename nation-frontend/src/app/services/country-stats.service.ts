import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CountryStats } from '../models/country-stats.interface';

@Injectable({
  providedIn: 'root'
})
export class CountryStatsService {
  private apiUrl = 'http://localhost:8080/api/country-stats';

  constructor(private http: HttpClient) {}

  getAllCountryStats(): Observable<CountryStats[]> {
    return this.http.get<CountryStats[]>(this.apiUrl);
  }
}