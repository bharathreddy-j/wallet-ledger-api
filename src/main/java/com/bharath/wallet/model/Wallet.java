package com.bharath.wallet.model;

import java.math.BigDecimal;
import java.util.UUID;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;

@Entity 
@Table(name = "Wallets")
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "owner_name", nullable = false, length = 100)
    private String ownerName;
    @Column (name ="owner_email", nullable = false, length = 150, unique = true)
    private String ownerEmail;
    @Column (nullable = false, precision = 19, scale = 4)
    private BigDecimal balance;
    @Enumerated(EnumType.STRING)
    private WalletStatus status;

    @Version
    private Long version;

    @CreationTimestamp 
    @Column (name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column (name = "updated_at", nullable = false)
    private Instant updatedAt;
}