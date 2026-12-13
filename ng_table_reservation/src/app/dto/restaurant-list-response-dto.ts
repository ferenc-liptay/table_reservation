import { RestaurantDTO } from "./restaurant-dto";

export class RestaurantListResponseDTO {

    restaurantList: RestaurantDTO[];

    constructor(restaurantList: RestaurantDTO[]){
        this.restaurantList = restaurantList;
    }
}
