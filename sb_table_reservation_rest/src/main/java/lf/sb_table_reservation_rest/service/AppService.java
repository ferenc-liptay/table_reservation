package lf.sb_table_reservation_rest.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lf.sb_table_reservation_rest.dto.AvailableTimesResponseDTO;
import lf.sb_table_reservation_rest.dto.ReservationDateRequestDTO;
import lf.sb_table_reservation_rest.dto.RestaurantDTO;
import lf.sb_table_reservation_rest.dto.RestaurantListResponseDTO;
import lf.sb_table_reservation_rest.model.Restaurant;
import lf.sb_table_reservation_rest.repository.ReservationRepository;
import lf.sb_table_reservation_rest.repository.RestaurantRepository;

@Service
public class AppService {
	
	private RestaurantRepository restaurantRepo;
	private ReservationRepository reservationRepo;
	
	@Autowired
	public AppService(RestaurantRepository restaurantRepo, ReservationRepository reservationRepo) {
		super();
		this.restaurantRepo = restaurantRepo;
		this.reservationRepo = reservationRepo;
	}

	public RestaurantListResponseDTO getRestaurantList() {
		Iterable<Restaurant> allRestaurants = restaurantRepo.findAll();
		List<RestaurantDTO> restaurantDTOList = new ArrayList<>();
		
		for(Restaurant restaurant : allRestaurants) {
			restaurantDTOList.add(
					new RestaurantDTO(
							restaurant.getId(),
							restaurant.getName()
							)
					);
		}
		return new RestaurantListResponseDTO(restaurantDTOList);
	}

	public AvailableTimesResponseDTO getAvailableTimes(ReservationDateRequestDTO reservationDateRequestDTO) {
		
		
		return null;
	}
	
	

}
