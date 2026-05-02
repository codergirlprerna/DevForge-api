package com.devforge.api.repository;

import com.devforge.api.model.ToolHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;

@Repository
public interface ToolHistoryRepository extends JpaRepository<ToolHistory, Long> {
    Page<ToolHistory> findByUserFirebaseUidOrderByUsedAtDesc(String firebaseUid, Pageable pageable);
    long countByUserFirebaseUidAndUsedAtAfter(String firebaseUid, Instant after);

    @Modifying
    @Transactional
    @Query("DELETE FROM ToolHistory h WHERE h.usedAt < :cutoff")
    void deleteOlderThan(@Param("cutoff") Instant cutoff);
}
