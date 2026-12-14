export class AvailableTimesDTO {
    startingTime: string;
    endingTime: string;

    constructor(startingTime: string, endingTime: string){
        this.startingTime = startingTime;
        this.endingTime = endingTime;
    }
}
