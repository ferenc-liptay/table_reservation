package lf.sb_table_reservation_rest.model;

import java.time.LocalTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("restaurant")
public class Restaurant {
	
	@Id
	@Column("id")
	private Integer id;
	@Column("name")
	private String name;
	@Column("opening_time")
	private LocalTime openingTime;
	@Column("closing_time")
	private LocalTime closingTime;
	@Column("max_capacity")
	private Integer maxCapacity;
	
	public Restaurant(Integer id, String name, LocalTime openingTime, LocalTime closingTime, Integer maxCapacity) {
		super();
		this.id = id;
		this.name = name;
		this.openingTime = openingTime;
		this.closingTime = closingTime;
		this.maxCapacity = maxCapacity;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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
	
	

}
