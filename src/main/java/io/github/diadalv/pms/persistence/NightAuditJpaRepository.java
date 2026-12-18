package io.github.diadalv.pms.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface NightAuditJpaRepository extends JpaRepository<NightAuditEntity, LocalDate> {
}