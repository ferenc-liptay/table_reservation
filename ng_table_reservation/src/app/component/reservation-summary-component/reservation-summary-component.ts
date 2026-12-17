import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { SimpleService } from '../../service/simple-service';
import { AvailableTimesResponseDTO } from '../../dto/available-times-response-dto';
import { AvailableTimesDTO } from '../../dto/available-times-dto';

@Component({
  imports: [CommonModule, FormsModule],
  selector: 'app-reservation-summary-component',
  styleUrl: './reservation-summary-component.css',
  templateUrl: './reservation-summary-component.html',
})
export class ReservationSummaryComponent {


 
  private router: Router;
  private simpleService: SimpleService;
  availableTimesResponseDTO: AvailableTimesResponseDTO | null;

  public constructor(router: Router, simpleService: SimpleService){
   
    this.router = router;
    this.simpleService = simpleService;
    this.availableTimesResponseDTO = this.simpleService.getAvailableTimesResponseDTO();
  }

  selectTime(availableTime: AvailableTimesDTO) {
    if(availableTime !== null){
      this.simpleService.setAvailableTimesDTO(availableTime);
      this.router.navigate(['/summary']);
    } else {
      this.router.navigate(['']);
    }
}
  
}
