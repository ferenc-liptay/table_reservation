package lf.sb_table_reservation_rest.dto;

import java.time.LocalTime;

public class SQLRestaurantReservationDTO {

	private Integer restaurantId;
	private LocalTime openingTime;
	private LocalTime closingTime;
	private Integer maxCapacity;
	private Integer guestCount;
	private LocalTime startingTime;
	private LocalTime endingTime;

	public SQLRestaurantReservationDTO(Integer restaurantId, LocalTime openingTime, LocalTime closingTime,
			Integer maxCapacity, Integer guestCount, LocalTime startingTime, LocalTime endingTime) {
		super();
		this.restaurantId = restaurantId;
		this.openingTime = openingTime;
		this.closingTime = closingTime;
		this.maxCapacity = maxCapacity;
		this.guestCount = guestCount;
		this.startingTime = startingTime;
		this.endingTime = endingTime;
	}

	public Integer getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(Integer restaurantId) {
		this.restaurantId = restaurantId;
	}

	public LocalTime getOpeningTime() {
		return openingTime;
	}

	public void setOpeningTime(LocalTime openingTime) {
		this.openingTime = openingTime;
	}

	public LocalTime getClosingTime() {
		return closingTime;
	}

	public void setClosingTime(LocalTime closingTime) {
		this.closingTime = closingTime;
	}

	public Integer getMaxCapacity() {
		return maxCapacity;
	}

	public void setMaxCapacity(Integer maxCapacity) {
		this.maxCapacity = maxCapacity;
	}

	public Integer getGuestCount() {
		return guestCount;
	}

	public void setGuestCount(Integer guestCount) {
		this.guestCount = guestCount;
	}

	public LocalTime getStartingTime() {
		return startingTime;
	}

	public void setStartingTime(LocalTime startingTime) {
		this.startingTime = startingTime;
	}

	public LocalTime getEndingTime() {
		return endingTime;
	}

	public void setEndingTime(LocalTime endingTime) {
		this.endingTime = endingTime;
	}

}
