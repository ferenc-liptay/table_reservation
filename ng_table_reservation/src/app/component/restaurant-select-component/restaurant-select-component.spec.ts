import { ComponentFixture, TestBed } from '@angular/core/testing';
import { RestaurantSelectComponent } from './restaurant-select-component';

describe('RestaurantSelectComponent', () => {
  let component: RestaurantSelectComponent;
  let fixture: ComponentFixture<RestaurantSelectComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantSelectComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(RestaurantSelectComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
