package com.upi.payment.repository;

import com.upi.payment.model.IdempotencyKey;
import com.upi.payment.model.enums.IdempotencyState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface IdempotencyKeyRepository extends JpaRepository<IdempotencyKey, String> {

    Optional<IdempotencyKey> findByKeyHash(String keyHash);

    boolean existsByKeyHash(String keyHash);

    List<IdempotencyKey> findByState(IdempotencyState state);

    long deleteByExpiresAtBefore(Instant cutoff);
}
