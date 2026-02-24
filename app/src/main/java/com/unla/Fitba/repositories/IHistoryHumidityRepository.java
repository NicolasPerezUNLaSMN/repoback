package com.unla.Fitba.repositories;

import java.io.Serializable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.unla.Fitba.entities.HistoryHumidity;

public interface IHistoryHumidityRepository extends JpaRepository<HistoryHumidity, Serializable> {

	@Query(value = "select * from history_humidity h where h.id_station=:idStation and h.year=:year", nativeQuery = true)
	HistoryHumidity findByIdStationAndYear(@Param("idStation") int idStation, @Param("year") int year);
}
