package lf.sb_table_reservation_rest.dto;

import java.util.List;

public class RestaurantListResponseDTO {
	
	private List<RestaurantDTO> restaurantList;

	public RestaurantListResponseDTO(List<RestaurantDTO> restaurantList) {
		super();
		this.restaurantList = restaurantList;
	}

	public List<RestaurantDTO> getRestaurantList() {
		return restaurantList;
	}

	public void setRestaurantList(List<RestaurantDTO> restaurantList) {
		this.restaurantList = restaurantList;
	}
	
	

}
