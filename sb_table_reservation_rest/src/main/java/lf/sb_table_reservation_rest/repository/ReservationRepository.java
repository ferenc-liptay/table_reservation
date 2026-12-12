package lf.sb_table_reservation_rest.repository;

import org.springframework.data.repository.CrudRepository;

import lf.sb_table_reservation_rest.model.Reservation;

public interface ReservationRepository extends CrudRepository<Reservation, Integer> {

}
