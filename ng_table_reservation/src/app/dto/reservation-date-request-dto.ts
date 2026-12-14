import { ReservationDTO } from "./reservation-dto";

export class ReservationDateRequestDTO {
    restaurantId: number;
    guestCount: number;
    date: string;

    constructor(restaurantId: number, guestCount: number, date: string){
        this.restaurantId = restaurantId;
        this.guestCount = guestCount;
        this.date = date;
    }
}
