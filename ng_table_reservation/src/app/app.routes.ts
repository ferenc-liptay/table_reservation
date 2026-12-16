import { Routes } from '@angular/router';
import { RestaurantSelectComponent } from './component/restaurant-select-component/restaurant-select-component';
import { BookingDetailsComponent } from './component/booking-details-component/booking-details-component';
import { ReservationDateComponent } from './component/reservation-date-component/reservation-date-component';
import { ReservationSummaryComponent } from './component/reservation-summary-component/reservation-summary-component';
import { SummaryComponent } from './component/summary-component/summary-component';

export const routes: Routes = [
    {path: '', component: RestaurantSelectComponent},
    {path: 'details', component: BookingDetailsComponent},
    {path: 'date', component: ReservationDateComponent},
    {path: 'available-times', component: ReservationSummaryComponent},
    {path: 'summary', component: SummaryComponent}
];
