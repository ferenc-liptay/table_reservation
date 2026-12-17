
import { HttpClient } from '@angular/common/http';
import { Component, signal, WritableSignal } from '@angular/core';
import { SimpleService } from '../../service/simple-service';
import { RestaurantDTO } from '../../dto/restaurant-dto';
import { ReservationDTO } from '../../dto/reservation-dto';
import { ReservationDateRequestDTO } from '../../dto/reservation-date-request-dto';
import { AvailableTimesDTO } from '../../dto/available-times-dto';
import { ReservationResponseDTO } from '../../dto/reservation-response-dto';
import { ReservationRequestDTO } from '../../dto/reservation-request-dto';
import { Router } from '@angular/router';

@Component({
  imports: [],
  selector: 'app-summary-component',
  styleUrl: './summary-component.css',
  templateUrl: './summary-component.html',
})
export class SummaryComponent {


  private http: HttpClient;
  private simpleservice: SimpleService;
  private router: Router;
  private restaurantDTO: RestaurantDTO | null;
  private reservationDTO:  ReservationDTO | null;
  private reservationDateRequestDTO: ReservationDateRequestDTO | null;
  private availableTimesDTO: AvailableTimesDTO | null;
  successMessage: WritableSignal<string>;
  errorMessage: WritableSignal<string>;


  public constructor(http: HttpClient, simpleService: SimpleService, router: Router){
    this.http = http;
    this.simpleservice = simpleService;
    this.router = router;
    this.restaurantDTO = this.simpleservice.getRestaurantDTO();
    this.reservationDTO = this.simpleservice.getReservationDTO();
    this.reservationDateRequestDTO = this.simpleservice.getReservationDateRequestDTO();
    this.availableTimesDTO = this.simpleservice.getAvailableTimesDTO();
    this.successMessage = signal("");
    this.errorMessage = signal("");
  }

  sendReservation() {
    if(this.restaurantDTO !== null &&
      this.reservationDTO !== null &&
      this.reservationDateRequestDTO !== null &&
      this.availableTimesDTO !== null
    ){
      let reservation = this.http.post<ReservationResponseDTO>("http://localhost:8080/restaurant/reservation", new ReservationRequestDTO(
        this.restaurantDTO.id,
        this.reservationDTO.guestName,
        this.reservationDTO.email,
        this.reservationDTO.phone,
        this.reservationDTO.comment,
        this.reservationDateRequestDTO.guestCount,
        this.reservationDateRequestDTO.reservationDate,
        this.availableTimesDTO.startingTime,
        this.availableTimesDTO.endingTime
  
      ));
      reservation.subscribe(
        response => {
          if(response.response === "OK"){
            this.successMessage.set("Reservation successfully saved!");
            
          } else {
            this.errorMessage.set("Reservation failed!");
            
          }
        }
      )

    } else {
      this.router.navigate(['']);
    }
}
}
