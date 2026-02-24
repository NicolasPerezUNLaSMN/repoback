package com.unla.Fitba.repositories;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.unla.Fitba.entities.StationsData;

@Repository
public interface IStationsDataRepository extends JpaRepository<StationsData, Serializable> {
    @Query(value = "SELECT * FROM stations_data WHERE id = (SELECT MAX(id) from stations_data where id_station = :station_id)", nativeQuery = true)
    StationsData findTopByStationIdOrderByUpdatedAtDesc(@Param("station_id") int stationId);

    List<StationsData> findAllByStationIdAndDateBetween(int station_id, LocalDate dateSince, LocalDate dateUntil);

    @Query(value = "SELECT * FROM stations_data s WHERE id_station = :station_id AND CONCAT(s.DATE, ' ', s.TIME) >= CONCAT(:fechaDesde, ' ', :horaDesde) AND CONCAT(s.DATE, ' ', s.TIME) < CONCAT(:fechaHasta, ' ', :horaHasta)", nativeQuery = true)
    List<StationsData> findAllByStationIdAndBetweenDateAndHour(@Param("station_id") int station_id,
            @Param("fechaDesde") LocalDate dateSince, @Param("horaDesde") LocalTime hourSince,
            @Param("fechaHasta") LocalDate dateUntil, @Param("horaHasta") LocalTime hourUntil);

    @Query(value = "SELECT CONCAT(s.date, ' ', s.time) AS datetimeCombined FROM stations_data s WHERE id_station = :station_id ORDER BY CONCAT(s.date, ' ', s.time) DESC LIMIT 1", nativeQuery = true)
    String findLastDateSaved(@Param("station_id") int station_id);
}