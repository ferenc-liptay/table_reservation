import { HttpClient } from '@angular/common/http';
import { Component, signal, WritableSignal } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { RestaurantListResponseDTO } from '../../dto/restaurant-list-response-dto';
import { RestaurantDTO } from '../../dto/restaurant-dto';
import { SimpleService } from '../../service/simple-service';

@Component({
  imports: [CommonModule, FormsModule],
  selector: 'app-restaurant-select-component',
  styleUrl: './restaurant-select-component.css',
  templateUrl: './restaurant-select-component.html',
})
export class RestaurantSelectComponent {

  private http: HttpClient;
  private router: Router;
  private simpleService: SimpleService;
  restaurantList: WritableSignal <RestaurantDTO[]>;
  selectedRestaurantDTO: WritableSignal <RestaurantDTO | null>;

  public constructor(http: HttpClient, router: Router, simpleService: SimpleService){
    this.http = http;
    this.router = router;
    this.simpleService = simpleService;
    this.restaurantList = signal([]);
    this.selectedRestaurantDTO = signal(null);

    this.loadAllRestaurants();
  }

  loadAllRestaurants() {
    let getRestaurantList = this.http.get<RestaurantListResponseDTO>("http://localhost:8080/restaurant/select");
    getRestaurantList.subscribe(
      response => {
        this.simpleService.setRestaurantListResponse(response);
        this.restaurantList.set(response.restaurantList);
      }
    )
}

selectedRestaurant(restaurantDTO: RestaurantDTO | null) {
  if(restaurantDTO !== null){
    this.simpleService.setRestaurantDTO(restaurantDTO);
    this.router.navigate(['/details']);
  }
  }
}
