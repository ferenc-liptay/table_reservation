import { AvailableTimesDTO } from "./available-times-dto";

export class AvailableTimesResponseDTO {
    reservationDate: string;
    availableTimesDTO: AvailableTimesDTO[];

    constructor(reservationDate: string, availableTimesDTO: AvailableTimesDTO[]){
        this.reservationDate = reservationDate;
        this.availableTimesDTO = availableTimesDTO;
    }
}
