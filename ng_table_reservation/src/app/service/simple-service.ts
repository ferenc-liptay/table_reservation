import { Injectable, signal, WritableSignal } from "@angular/core";
import { RestaurantListResponseDTO } from "../dto/restaurant-list-response-dto";

@Injectable({
    providedIn: 'root',
})
export class SimpleService {
    private restaurantListResponse: RestaurantListResponseDTO | null;
    private restaurantId: WritableSignal <number>;

    constructor(){
        this.restaurantListResponse = null;
        this.restaurantId = signal(0);
    }

    setRestaurantListResponse(restaurantListResponse: RestaurantListResponseDTO){
        this.restaurantListResponse = restaurantListResponse;
    }

    getRestaurantListResponse(){
        return this.restaurantListResponse;
    }

    setRestaurantId(restaurantId: number){
        this.restaurantId.set(restaurantId);
    }

    getRestaurantId(){
        return this.restaurantId;
    }
}
