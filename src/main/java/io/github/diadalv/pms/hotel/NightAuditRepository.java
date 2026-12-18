package io.github.diadalv.pms.hotel;

import java.time.LocalDate;

public interface NightAuditRepository {

    boolean existsFor(LocalDate businessDate);

    void save(LocalDate businessDate);
}