package io.github.diadalv.pms.hotel;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class InMemoryNightAuditRepository implements NightAuditRepository {

    private final Set<LocalDate> auditedDates = new HashSet<>();

    @Override
    public boolean existsFor(LocalDate businessDate) {
        return auditedDates.contains(businessDate);
    }

    @Override
    public void save(LocalDate businessDate) {
        auditedDates.add(businessDate);
    }
}