import { Routes } from '@angular/router';
import { RestaurantSelectComponent } from './component/restaurant-select-component/restaurant-select-component';
import { BookingDetailsComponent } from './component/booking-details-component/booking-details-component';

export const routes: Routes = [
    {path: '', component: RestaurantSelectComponent},
    {path: 'details', component: BookingDetailsComponent}
];
