import { Component } from '@angular/core';
import { RouterLink, Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-test-stats',
  standalone: true,
  imports: [RouterLink],
  template: `
    <div>
      <h1>🎉 TEST STATS PAGE LOADED SUCCESSFULLY! 🎉</h1>
      <p>Current URL: {{ currentUrl }}</p>
      <p>Route params: {{ routeParams }}</p>
      <a routerLink="/">← Back to Home</a>
    </div>
  `
})
export class TestStatsComponent {
  currentUrl: string = '';
  routeParams: string = '';

  constructor(private router: Router, private route: ActivatedRoute) {
    console.log('🚀 TestStatsComponent loaded successfully!');
    console.log('Current URL:', this.router.url);
    console.log('Route snapshot:', this.route.snapshot);
    
    this.currentUrl = this.router.url;
    this.routeParams = JSON.stringify(this.route.snapshot.params);
  }
}