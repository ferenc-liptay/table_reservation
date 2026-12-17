import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { SimpleService } from '../../service/simple-service';
import { AvailableTimesResponseDTO } from '../../dto/available-times-response-dto';
import { ReservationDateRequestDTO } from '../../dto/reservation-date-request-dto';

@Component({
  imports: [FormsModule],
  selector: 'app-reservation-date-component',
  styleUrl: './reservation-date-component.css',
  templateUrl: './reservation-date-component.html',
})
export class ReservationDateComponent {

  private http: HttpClient;
  private router: Router;
  private simpleService: SimpleService;
  private today: string;

  constructor(http: HttpClient, router: Router, simpleService: SimpleService){
    this.http = http;
    this.router = router;
    this.simpleService = simpleService;
    this.today = new Date().toISOString().split('T')[0];
  }
  
  

getAvailableTimes(form: NgForm) {
  let getRestaurant = this.simpleService.getRestaurantDTO();
  
  if(getRestaurant !== null){
    let reservationDateRequestDTO = new ReservationDateRequestDTO(
        getRestaurant?.id,
        form.value.guestCount,
        form.value.date
    );

    this.simpleService.setReservationDateRequestDTO(reservationDateRequestDTO);

    let dateRequest = this.http.post<AvailableTimesResponseDTO>("http://localhost:8080/restaurant/available-times", reservationDateRequestDTO);
    dateRequest.subscribe(
      response => {
        console.log(response);
        this.simpleService.setAvailableTimesResponseDTO(response);
        this.router.navigate(['/available-times']);
      }
    )

  }else {
    this.router.navigate(['']);
  }
}
}
