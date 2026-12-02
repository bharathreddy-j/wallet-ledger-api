package com.bharath.wallet.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity 
@Table (name = "transactions",
    indexes = {
        @Index(name = "idx_transaction_source_wallet_id", columnList = "source_wallet_id"),
        @Index(name = "idx_transaction_destination_wallet_id", columnList = "destination_wallet_id"),
        @Index(name = "idx_transaction_created_at", columnList = "created_at")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Transaction {
    @Id 
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID id;

    @Column (name = "reference_id", nullable = false, length = 100, unique = true)
    private String referenceId; 

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_wallet_id", nullable = false)
    private Wallet sourceWallet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_wallet_id", nullable = false)
    private Wallet destinationWallet;
    
    @Column (nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private TransactionType type;
    
    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private TransactionStatus status;   

    @Column (length = 225)
    private String description;

    @CreationTimestamp 
    @Column (name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

}
