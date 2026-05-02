package com.devforge.api.repository;

import com.devforge.api.model.Snippet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SnippetRepository extends JpaRepository<Snippet, Long> {
    Page<Snippet> findByUserFirebaseUid(String firebaseUid, Pageable pageable);

    @Query("SELECT s FROM Snippet s WHERE s.user.firebaseUid = :uid AND " +
            "(LOWER(s.title) LIKE LOWER(CONCAT('%',:q,'%')) OR " +
            "LOWER(s.language) LIKE LOWER(CONCAT('%',:q,'%')))")
    Page<Snippet> searchByUser(@Param("uid") String uid, @Param("q") String query, Pageable pageable);

    Optional<Snippet> findByShareToken(String shareToken);
    long countByUserFirebaseUid(String firebaseUid);
}
