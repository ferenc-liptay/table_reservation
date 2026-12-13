import { Injectable} from "@angular/core";
import { RestaurantListResponseDTO } from "../dto/restaurant-list-response-dto";
import { RestaurantDTO } from "../dto/restaurant-dto";
import { ReservationDTO } from "../dto/reservation-dto";

@Injectable({
    providedIn: 'root',
})
export class SimpleService {
    private restaurantListResponse: RestaurantListResponseDTO | null;
    private restaurantDTO: RestaurantDTO | null;
    private reservationDTO: ReservationDTO | null;

    constructor(){
        this.restaurantListResponse = null;
        this.restaurantDTO = null;
        this.reservationDTO = null;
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
}
