package io.github.diadalv.pms.reservation;

import io.github.diadalv.pms.room.Room;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationRepository {

    void save(Reservation reservation);

    List<Reservation> findAll();

    Optional<Reservation> findById(UUID id);

    boolean hasOverlappingReservation(Room room, LocalDate arrival, LocalDate departure);
}