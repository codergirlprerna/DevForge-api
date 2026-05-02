package com.devforge.api.repository;

import com.devforge.api.model.Collection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CollectionRepository extends JpaRepository<Collection, Long> {
    List<Collection> findByUserFirebaseUid(String firebaseUid);
    long countByUserFirebaseUid(String firebaseUid);
}
