import { RestaurantDTO } from "./restaurant-dto";

export class ReservationDTO {
    restaurantDTO: RestaurantDTO;
    guestName: string;
    email: string;
    phone: string;
    comment: string;

    constructor(
        restaurantDTO: RestaurantDTO,
        guestName: string,
        email: string,
        phone: string,
        comment: string,
        ){

            this.restaurantDTO = restaurantDTO;
            this.guestName = guestName;
            this.email = email;
            this.phone = phone;
            this.comment = comment;
        }

}
