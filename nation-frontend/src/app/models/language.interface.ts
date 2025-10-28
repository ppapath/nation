export interface Language {
  countryId: number;
  languageId: number;
  official: boolean;
  language: {
    languageId: number;
    language: string;
  };
}
