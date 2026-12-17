import { ReservationDTO } from "./reservation-dto";

export class ReservationDateRequestDTO {
    restaurantId: number;
    guestCount: number;
    reservationDate: string;

    constructor(restaurantId: number, guestCount: number, reservationDate: string){
        this.restaurantId = restaurantId;
        this.guestCount = guestCount;
        this.reservationDate = reservationDate;
    }
}
