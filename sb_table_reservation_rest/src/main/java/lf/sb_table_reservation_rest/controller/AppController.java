package lf.sb_table_reservation_rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lf.sb_table_reservation_rest.dto.AvailableTimesResponseDTO;
import lf.sb_table_reservation_rest.dto.ReservationDateRequestDTO;
import lf.sb_table_reservation_rest.dto.ReservationRequestDTO;
import lf.sb_table_reservation_rest.dto.ReservationResponseDTO;
import lf.sb_table_reservation_rest.dto.RestaurantListResponseDTO;
import lf.sb_table_reservation_rest.service.AppService;

@CrossOrigin("*")
@RestController
public class AppController {

	private AppService service;

	@Autowired
	public AppController(AppService service) {
		super();
		this.service = service;
	}

	@GetMapping("/restaurant/select")
	public ResponseEntity<RestaurantListResponseDTO> getRestaurants() {

		RestaurantListResponseDTO dto = service.getRestaurantList();

		return ResponseEntity.ok(dto);
	}
	
	@PostMapping("restaurant/available-times")
	public ResponseEntity<AvailableTimesResponseDTO> getAvailableTimes(
			@RequestBody ReservationDateRequestDTO reservationDateRequestDTO
			){
		
		AvailableTimesResponseDTO dto = service.getAvailableTimes(reservationDateRequestDTO);
		
		return ResponseEntity.ok(dto);
	}
	
	@PostMapping("restaurant/reservation")
	public ResponseEntity<ReservationResponseDTO> finishReservation(
			@RequestBody ReservationRequestDTO reservationRequestDTO
			){
		
		ReservationResponseDTO dto = service.saveReservation(reservationRequestDTO);
		
		return ResponseEntity.ok(dto);
	}
	

}
