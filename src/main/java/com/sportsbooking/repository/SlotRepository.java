package com.sportsbooking.repository;

import com.sportsbooking.entity.SlotEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SlotRepository extends JpaRepository<SlotEntity, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<SlotEntity> findById(Long id);

    @Query("""
        SELECT s FROM SlotEntity s
        WHERE s.venue.sportCode = :sportCode
        AND s.startTime >= :start
        AND s.endTime <= :end
        AND s.booked = false
    """)
    List<SlotEntity> findAvailableSlots(
        String sportCode,
        LocalDateTime start,
        LocalDateTime end
    );
}
