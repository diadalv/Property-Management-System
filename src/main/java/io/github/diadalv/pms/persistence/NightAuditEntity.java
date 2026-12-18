package io.github.diadalv.pms.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "night_audits")
public class NightAuditEntity {

    @Id
    @Column(name = "business_date")
    private LocalDate businessDate;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    protected NightAuditEntity() {
    }

    public NightAuditEntity(LocalDate businessDate, LocalDateTime completedAt) {
        this.businessDate = businessDate;
        this.completedAt = completedAt;
    }

    public LocalDate getBusinessDate() { return businessDate; }
    public LocalDateTime getCompletedAt() { return completedAt; }
}