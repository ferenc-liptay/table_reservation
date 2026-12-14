package lf.sb_table_reservation_rest.dto;

import java.time.LocalDate;

public class ReservationDateRequestDTO {
	private Integer restaurantId;
	private LocalDate reservationDate;
	private Integer guestCount;
	
	public ReservationDateRequestDTO(Integer restaurantId, LocalDate reservationDate, Integer guestCount) {
		super();
		this.restaurantId = restaurantId;
		this.reservationDate = reservationDate;
		this.guestCount = guestCount;
	}

	public Integer getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(Integer restaurantId) {
		this.restaurantId = restaurantId;
	}

	public LocalDate getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(LocalDate reservationDate) {
		this.reservationDate = reservationDate;
	}

	public Integer getGuestCount() {
		return guestCount;
	}

	public void setGuestCount(Integer guestCount) {
		this.guestCount = guestCount;
	}
	
	
}
