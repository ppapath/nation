import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Language } from '../models/language.interface';
import { CountryLanguageDto } from '../models/country-language-dto.interface';

@Injectable({
  providedIn: 'root'
})
export class LanguagesService {
  private apiUrl = 'http://localhost:8080/api/country-languages';
  
  constructor(private http: HttpClient) {}

  // New DTO methods (recommended)
  getAllLanguagesDto(): Observable<CountryLanguageDto[]> {
    return this.http.get<CountryLanguageDto[]>(this.apiUrl);
  }
  
  getLanguagesByCountryIdDto(countryId: number): Observable<CountryLanguageDto[]> {
    return this.http.get<CountryLanguageDto[]>(`${this.apiUrl}/country/${countryId}`);
  }
}
