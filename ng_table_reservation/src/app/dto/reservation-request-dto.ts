export class ReservationRequestDTO {
    restaurantId: number;
    guestName: string;
    email: string;
    phone: string;
    comment: string;
    guestCount: number;
    date: string;
    startingTime: string;
    endingTime: string;

    constructor(
        restaurantId: number,
        guestName: string,
        email: string,
        phone: string,
        comment: string,
        guestCount: number,
        date: string,
        startingTime: string,
        endingTime: string
    ){
        this.restaurantId = restaurantId;
        this.guestName = guestName;
        this.email = email;
        this.phone = phone;
        this.comment = comment;
        this.guestCount = guestCount;
        this.date = date;
        this.startingTime = startingTime;
        this.endingTime = endingTime;
        
    }
}
