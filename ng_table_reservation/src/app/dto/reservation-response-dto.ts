export class ReservationResponseDTO {
    reservationId: number;
    response: string;

    constructor(reservationId: number, response: string){
        this.reservationId = reservationId;
        this.response = response;
        
    }

}
