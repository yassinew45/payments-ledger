package com.yassine.ledger.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Generated;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class LedgerEntry {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private UUID transferId;

    @Column(nullable = false)
    private UUID accountId;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(nullable = false, insertable = false, updatable = false)
    @Generated
    private OffsetDateTime createdAt;

    public LedgerEntry(UUID transferId, UUID accountId, BigDecimal amount) {
        this.transferId = transferId;
        this.accountId = accountId;
        this.amount = amount;
    }
}