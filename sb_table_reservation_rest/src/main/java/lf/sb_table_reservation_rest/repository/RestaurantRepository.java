package lf.sb_table_reservation_rest.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import lf.sb_table_reservation_rest.dto.SQLRestaurantReservationDTO;
import lf.sb_table_reservation_rest.model.Restaurant;

public interface RestaurantRepository extends CrudRepository<Restaurant, Integer>{

	@Query("SELECT restaurant.id, opening_time, closing_time, max_capacity, guest_count, starting_time, ending_time FROM table_reservation_db.restaurant\r\n"
			+ "INNER JOIN table_reservation_db.reservation\r\n"
			+ "ON restaurant.id = reservation.restaurant_id\r\n"
			+ "WHERE restaurant.id = :restaurantId\r\n"
			+ "AND reservation_date = :reservationDate")
	List<SQLRestaurantReservationDTO> getReservationsByDate(@Param("restaurantId") Integer restaurantId, @Param("reservationDate") LocalDate reservationDate);
}
