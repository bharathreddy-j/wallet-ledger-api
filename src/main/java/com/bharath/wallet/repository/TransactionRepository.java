package com.bharath.wallet.repository;

import com.bharath.wallet.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Repository 
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
   Optional<Transaction> findByReferenceId(String referenceId);

   boolean existsByReferenceId(String referenceId);

   Page<Transaction> findBySourceWalletIdOrDestinationWalletIdOrderByCreatedAtDesc(
    UUID sourceWalletId, UUID destinationWalletId, Pageable pageable);
}