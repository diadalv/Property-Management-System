package io.github.diadalv.pms.reservation;

import io.github.diadalv.pms.guest.Guest;
import io.github.diadalv.pms.room.Room;
import org.junit.jupiter.api.Test;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryReservationRepositoryTest {

    @Test
    void findsReservationById() {
        Reservation reservation = new Reservation(new Guest("Maria", "Papadopoulou", null, null), new Room("506", 5, "Suite"), LocalDate.of(2026,12,21), LocalDate.of(2026,12,25), new BigDecimal("256.75"));
        InMemoryReservationRepository repository = new InMemoryReservationRepository();
        repository.save(reservation);
        Optional<Reservation> result = repository.findById(reservation.getId());
        assertTrue(result.isPresent());
        assertEquals(reservation, result.get());
    }

    @Test
    void returnsEmptyWhenReservationDoesNotExist() {
        UUID randomId = UUID.randomUUID();
        InMemoryReservationRepository repository = new InMemoryReservationRepository();
        Optional<Reservation> result = repository.findById(randomId);
        assertTrue(result.isEmpty());
    }

    @Test
    void savingSameReservationTwiceKeepsOneCopy() {
        Reservation reservation = new Reservation(new Guest("Maria", "Papadopoulou", null, null), new Room("506", 5, "Suite"), LocalDate.of(2026,12,21), LocalDate.of(2026,12,25), new BigDecimal("256.75"));
        InMemoryReservationRepository repository = new InMemoryReservationRepository();
        repository.save(reservation);
        repository.save(reservation);
        assertEquals(1, repository.findAll().size());
    }

}