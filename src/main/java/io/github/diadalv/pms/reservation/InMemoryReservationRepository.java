package io.github.diadalv.pms.reservation;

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
}