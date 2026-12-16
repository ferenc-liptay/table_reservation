import { Injectable} from "@angular/core";
import { RestaurantListResponseDTO } from "../dto/restaurant-list-response-dto";
import { RestaurantDTO } from "../dto/restaurant-dto";
import { ReservationDTO } from "../dto/reservation-dto";
import { ReservationDateRequestDTO } from "../dto/reservation-date-request-dto";
import { AvailableTimesResponseDTO } from "../dto/available-times-response-dto";
import { AvailableTimesDTO } from "../dto/available-times-dto";

@Injectable({
    providedIn: 'root',
})
export class SimpleService {
    private restaurantListResponse: RestaurantListResponseDTO | null;
    private restaurantDTO: RestaurantDTO | null;
    private reservationDTO: ReservationDTO | null;
    private reservationDateRequestDTO: ReservationDateRequestDTO | null;
    private availableTimesResponseDTO: AvailableTimesResponseDTO | null;
    private availableTimesDTO: AvailableTimesDTO | null;

    constructor(){
        this.restaurantListResponse = null;
        this.restaurantDTO = null;
        this.reservationDTO = null;
        this.reservationDateRequestDTO = null;
        this.availableTimesResponseDTO = null;
        this.availableTimesDTO = null;
    }

    setRestaurantListResponse(restaurantListResponse: RestaurantListResponseDTO){
        this.restaurantListResponse = restaurantListResponse;
    }

    getRestaurantListResponse(){
        return this.restaurantListResponse;
    }

    setRestaurantDTO(restaurantDTO: RestaurantDTO){
        this.restaurantDTO = restaurantDTO;
    }

    getRestaurantDTO(){
        return this.restaurantDTO;
    }

    setReservationDTO(reservationDTO: ReservationDTO){
        this.reservationDTO = reservationDTO;
    }

    getReservationDTO(){
        return this.reservationDTO;
    }

    setReservationDateRequestDTO(reservationDateRequestDTO: ReservationDateRequestDTO){
        this.reservationDateRequestDTO = reservationDateRequestDTO;
    }

    getReservationDateRequestDTO(){
        return this.reservationDateRequestDTO;
    }

    setAvailableTimesResponseDTO(availableTimesResponseDTO: AvailableTimesResponseDTO){
        this.availableTimesResponseDTO = availableTimesResponseDTO;
    }

    getAvailableTimesResponseDTO(){
        return this.availableTimesResponseDTO;
    }

    setAvailableTimesDTO(availableTimesDTO: AvailableTimesDTO){
        this.availableTimesDTO = availableTimesDTO;
    }

    getAvailableTimesDTO(){
        return this.availableTimesDTO;
    }
}
