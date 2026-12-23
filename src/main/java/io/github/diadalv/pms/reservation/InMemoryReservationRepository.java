package io.github.diadalv.pms.reservation;

import io.github.diadalv.pms.room.Room;

import java.time.LocalDate;
import java.util.*;

public class InMemoryReservationRepository implements ReservationRepository {

    private final Map<UUID, Reservation> reservations = new LinkedHashMap<>();

    @Override
    public void save(Reservation reservation) {
        reservations.put(reservation.getId(), reservation);
    }

    @Override
    public List<Reservation> findAll() {
        return List.copyOf(reservations.values());
    }

    @Override
    public Optional<Reservation> findById(UUID id) {
        return Optional.ofNullable(reservations.get(id));
    }

    @Override
    public boolean hasOverlappingReservation(Room room, LocalDate arrival, LocalDate departure){
        return reservations.values().stream().anyMatch(reservation -> reservation.getRoom().equals(room)
                && reservation.isActive()
                && reservation.overlaps(arrival, departure));
    }
}