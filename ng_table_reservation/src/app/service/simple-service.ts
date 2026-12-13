import { Injectable, signal, WritableSignal } from "@angular/core";
import { RestaurantListResponseDTO } from "../dto/restaurant-list-response-dto";
import { RestaurantDTO } from "../dto/restaurant-dto";

@Injectable({
    providedIn: 'root',
})
export class SimpleService {
    private restaurantListResponse: RestaurantListResponseDTO | null;
    private restaurantDTO: WritableSignal <RestaurantDTO | null>;

    constructor(){
        this.restaurantListResponse = null;
        this.restaurantDTO = signal(null);
    }

    setRestaurantListResponse(restaurantListResponse: RestaurantListResponseDTO){
        this.restaurantListResponse = restaurantListResponse;
    }

    getRestaurantListResponse(){
        return this.restaurantListResponse;
    }

    setRestaurantDTO(restaurantDTO: RestaurantDTO){
        this.restaurantDTO.set(restaurantDTO);
    }

    getRestaurantDTO(){
        return this.restaurantDTO;
    }
}
