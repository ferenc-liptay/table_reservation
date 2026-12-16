package lf.sb_table_reservation_rest.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservationRequestDTO {
	private Integer restaurantId;
	private String guestName;
	private String email;
	private String phone;
	private String comment;
	private Integer guestCount;
	private LocalDate date;
	private LocalTime startingTime;
	private LocalTime endingTime;
	
	public ReservationRequestDTO(Integer restaurantId, String guestName, String email, String phone, String comment,
			Integer guestCount, LocalDate date, LocalTime startingTime, LocalTime endingTime) {
		super();
		this.restaurantId = restaurantId;
		this.guestName = guestName;
		this.email = email;
		this.phone = phone;
		this.comment = comment;
		this.guestCount = guestCount;
		this.date = date;
		this.startingTime = startingTime;
		this.endingTime = endingTime;
	}

	public Integer getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(Integer restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getGuestName() {
		return guestName;
	}

	public void setGuestName(String guestName) {
		this.guestName = guestName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Integer getGuestCount() {
		return guestCount;
	}

	public void setGuestCount(Integer guestCount) {
		this.guestCount = guestCount;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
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
