import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [RouterLink, CommonModule],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent {
  title = 'Nation Data App';
  
  menuItems = [
    {
      title: 'Countries List',
      description: 'View all countries with their name, area, and country code',
      route: '/countries'
    },
    {
      title: 'Country Statistics',
      description: 'View country statistics with maximum GDP per population ratio',
      route: '/country-statistics'
    },
    {
      title: 'Country Overview',
      description: 'Comprehensive view with continent, region, population and GDP data with filters',
      route: '/country-overview'
    }
  ];
}