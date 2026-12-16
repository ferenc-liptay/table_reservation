package lf.sb_table_reservation_rest.dto;

public class ReservationResponseDTO {
	private Integer reservationId;
	private String response;

	public ReservationResponseDTO(Integer reservationId, String response) {
		super();
		this.reservationId = reservationId;
		this.response = response;
	}

	public Integer getReservationId() {
		return reservationId;
	}

	public void setReservationId(Integer reservationId) {
		this.reservationId = reservationId;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

}
