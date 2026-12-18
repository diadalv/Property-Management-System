package io.github.diadalv.pms.persistence;

import io.github.diadalv.pms.hotel.NightAuditRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class JpaNightAuditRepository implements NightAuditRepository {

    private final NightAuditJpaRepository jpaRepository;

    public JpaNightAuditRepository(NightAuditJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsFor(LocalDate businessDate) {
        return jpaRepository.existsById(businessDate);
    }

    @Override
    public void save(LocalDate businessDate) {
        jpaRepository.save(new NightAuditEntity(businessDate, LocalDateTime.now()));
    }
}