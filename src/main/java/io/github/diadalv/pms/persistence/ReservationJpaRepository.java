package io.github.diadalv.pms.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationJpaRepository extends JpaRepository<ReservationEntity, String> {
    @Query("""
        select count(r) > 0 from ReservationEntity r
        where r.roomNumber = :roomNumber
          and r.status in :activeStatuses
          and r.arrivalDate < :departure
          and r.departureDate > :arrival
        """)
    boolean existsActiveOverlapping(@Param("roomNumber") String roomNumber,
                                    @Param("activeStatuses") List<String> activeStatuses,
                                    @Param("arrival") LocalDate arrival,
                                    @Param("departure") LocalDate departure);
}