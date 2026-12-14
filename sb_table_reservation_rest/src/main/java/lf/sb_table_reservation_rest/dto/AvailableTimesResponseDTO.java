package lf.sb_table_reservation_rest.dto;

import java.time.LocalDate;
import java.util.List;

public class AvailableTimesResponseDTO {
	
	private LocalDate reservationDate;
	private List<AvailableTimesDTO> availableTimesDTO;
	
	public AvailableTimesResponseDTO(LocalDate reservationDate, List<AvailableTimesDTO> availableTimesDTO) {
		super();
		this.reservationDate = reservationDate;
		this.availableTimesDTO = availableTimesDTO;
	}

	public LocalDate getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(LocalDate reservationDate) {
		this.reservationDate = reservationDate;
	}

	public List<AvailableTimesDTO> getAvailableTimesDTO() {
		return availableTimesDTO;
	}

	public void setAvailableTimesDTO(List<AvailableTimesDTO> availableTimesDTO) {
		this.availableTimesDTO = availableTimesDTO;
	}
	
	
}
