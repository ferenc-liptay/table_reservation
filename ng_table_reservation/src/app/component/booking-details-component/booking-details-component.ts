import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { SimpleService } from '../../service/simple-service';
import { RestaurantDTO } from '../../dto/restaurant-dto';
import { ReservationDTO } from '../../dto/reservation-dto';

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
    this.selectedRestaurant = simpleService.getRestaurantDTO();
  }

  saveData(form: NgForm) {
    if(this.selectedRestaurant !== null){
      let reservationDTO = new ReservationDTO(
          this.selectedRestaurant,
          form.value.guestName,
          form.value.email,
          form.value.phone,
          form.value.comment
      );

      this.simpleService.setReservationDTO(reservationDTO);
      
      this.router.navigate(['/date']);
    } else {
      this.router.navigate(['']);
    }
  }

}
