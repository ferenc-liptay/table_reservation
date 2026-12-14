package lf.sb_table_reservation_rest.dto;

import java.time.LocalTime;

public class AvailableTimesDTO {
	private LocalTime startingTime;
	private LocalTime endingTime;
	
	public AvailableTimesDTO(LocalTime startingTime, LocalTime endingTime) {
		super();
		this.startingTime = startingTime;
		this.endingTime = endingTime;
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
