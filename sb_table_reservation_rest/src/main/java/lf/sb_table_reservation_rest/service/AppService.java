package lf.sb_table_reservation_rest.service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lf.sb_table_reservation_rest.dto.AvailableTimesDTO;
import lf.sb_table_reservation_rest.dto.AvailableTimesResponseDTO;
import lf.sb_table_reservation_rest.dto.ReservationDateRequestDTO;
import lf.sb_table_reservation_rest.dto.ReservationRequestDTO;
import lf.sb_table_reservation_rest.dto.ReservationResponseDTO;
import lf.sb_table_reservation_rest.dto.ReservationResponseStatus;
import lf.sb_table_reservation_rest.dto.RestaurantDTO;
import lf.sb_table_reservation_rest.dto.RestaurantListResponseDTO;
import lf.sb_table_reservation_rest.dto.SQLRestaurantReservationDTO;
import lf.sb_table_reservation_rest.model.Reservation;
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

	public AvailableTimesResponseDTO getAvailableTimes(ReservationDateRequestDTO requestDTO) {
		AvailableTimesResponseDTO dto = null;
		
		try {
			List<SQLRestaurantReservationDTO> dtoList = restaurantRepo.getReservationsByDate(requestDTO.getRestaurantId(),requestDTO.getReservationDate());
			List<AvailableTimesDTO> availableTimesList = new ArrayList<>();
			if(!dtoList.isEmpty()) {
				
				SQLRestaurantReservationDTO restaurantResDTO = dtoList.get(0);
				
				
				LocalTime openingTime = restaurantResDTO.getOpeningTime();
				LocalTime closingTime = restaurantResDTO.getClosingTime();
				Integer maxCapacity = restaurantResDTO.getMaxCapacity();
				
				for(LocalTime index = openingTime; index.isBefore(closingTime); index = index.plusHours(1)) {
					AvailableTimesDTO aTDTO = new AvailableTimesDTO(index, index.plusHours(1));
					
					Integer guestCount = 0;
					
					for(SQLRestaurantReservationDTO reservation : dtoList) {

						if(reservation.getStartingTime().equals(index) && reservation.getEndingTime().equals(index.plusHours(1))) {
							guestCount += reservation.getGuestCount();
							
							
						}
					}
					Integer freeCapacity = maxCapacity - guestCount;
					if(freeCapacity >= requestDTO.getGuestCount()) {
						availableTimesList.add(aTDTO);
						
					}
					
				}
				dto = new AvailableTimesResponseDTO(
						requestDTO.getReservationDate(),
						availableTimesList
						);
			}else {
				
				Optional<Restaurant> restaurantOpt = restaurantRepo.findById(requestDTO.getRestaurantId());
				
				if(restaurantOpt.isPresent()) {
					Restaurant restaurant = restaurantOpt.get();
					
					LocalTime openingTime = restaurant.getOpeningTime();
					LocalTime closingTime = restaurant.getClosingTime();
					
					for(LocalTime index = openingTime; index.isBefore(closingTime); index = index.plusHours(1)) {
						AvailableTimesDTO aTDTO = new AvailableTimesDTO(index, index.plusHours(1));

						availableTimesList.add(aTDTO);
					}
					dto = new AvailableTimesResponseDTO(
							requestDTO.getReservationDate(),
							availableTimesList
							);

				}

			}
			
		}catch(Exception e) {
			
		}
		
		return dto;
	}

	public ReservationResponseDTO saveReservation(ReservationRequestDTO resRequestDTO) {
		ReservationResponseDTO dto = null;
		
		try {
			
			Reservation reservation = reservationRepo.save(new Reservation(
					null,
					resRequestDTO.getRestaurantId(),
					resRequestDTO.getGuestName(),
					resRequestDTO.getEmail(),
					resRequestDTO.getPhone(),
					resRequestDTO.getComment(),
					resRequestDTO.getGuestCount(),
					resRequestDTO.getDate(),
					resRequestDTO.getStartingTime(),
					resRequestDTO.getEndingTime()
					));
			
			dto = new ReservationResponseDTO(
					reservation.getId(),
					ReservationResponseStatus.OK.toString()
					);
			
				} catch (Exception e) {
					dto = new ReservationResponseDTO(
							null,
							ReservationResponseStatus.ERROR.toString()
							);
				}

			return dto;
		}

}
