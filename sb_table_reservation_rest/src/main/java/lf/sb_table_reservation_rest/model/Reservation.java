package lf.sb_table_reservation_rest.model;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("reservation")
public class Reservation {

	@Id
	@Column("id")
	private Integer id;
	@Column("restaurant_id")
	private Integer restaurantId;
	@Column("guest_name")
	private String guestName;
	@Column("email")
	private String email;
	@Column("phone")
	private String phone;
	@Column("comment")
	private String comment;
	@Column("guest_count")
	private Integer guestCount;
	@Column("reservation_date")
	private LocalDate reservationDate;
	@Column("starting_time")
	private LocalTime startingTime;
	@Column("ending_time")
	private LocalTime endingTime;
	
	public Reservation(
			Integer id,
			Integer restaurantId, 
			String guestName, 
			String email,
			String phone, 
			String comment,
			Integer guestCount,
			LocalDate reservationDate,
			LocalTime startingTime,
			LocalTime endingTime
			) {
		
		super();
		this.id = id;
		this.restaurantId = restaurantId;
		this.guestName = guestName;
		this.email = email;
		this.phone = phone;
		this.comment = comment;
		this.guestCount = guestCount;
		this.reservationDate = reservationDate;
		this.startingTime = startingTime;
		this.endingTime = endingTime;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public LocalDate getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(LocalDate reservationDate) {
		this.reservationDate = reservationDate;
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
