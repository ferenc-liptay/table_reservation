import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { SimpleService } from '../../service/simple-service';
import { RestaurantDTO } from '../../dto/restaurant-dto';

@Component({
  imports: [CommonModule, FormsModule],
  selector: 'app-booking-details-component',
  styleUrl: './booking-details-component.css',
  templateUrl: './booking-details-component.html',
})
export class BookingDetailsComponent {

  private http: HttpClient;
  private router: Router;
  private simpleService: SimpleService;
  selectedRestaurant: RestaurantDTO | null;

  public constructor(http: HttpClient, router: Router, simpleService: SimpleService){
    this.http = http;
    this.router = router;
    this.simpleService = simpleService;
    this.selectedRestaurant = simpleService.getRestaurantDTO()();
  }


}
