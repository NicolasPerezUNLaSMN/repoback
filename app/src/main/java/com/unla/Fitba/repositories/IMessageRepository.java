package com.unla.Fitba.repositories;

import com.unla.Fitba.entities.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IMessageRepository extends JpaRepository<Message, Long> {
    
    @Query("SELECT m FROM Message m WHERE m.stationId = :stationId ORDER BY m.createdAt ASC")
    List<Message> findByStationIdOrderByCreatedAtAsc(@Param("stationId") Long stationId);
    
    @Query("SELECT m FROM Message m WHERE m.stationId = :stationId AND m.createdAt > :lastDataUpdate ORDER BY m.createdAt ASC")
    List<Message> findByStationIdAndCreatedAtAfterOrderByCreatedAtAsc(
        @Param("stationId") Long stationId, 
        @Param("lastDataUpdate") LocalDateTime lastDataUpdate
    );
}