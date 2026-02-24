package com.unla.Fitba.repositories;

import java.io.Serializable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.unla.Fitba.entities.HistoryPressure;

public interface IHistoryPressureRepository extends JpaRepository<HistoryPressure, Serializable> {

	@Query(value = "select * from history_pressure h where h.id_station=:idStation and h.year=:year", nativeQuery = true)
	HistoryPressure findByIdStationAndYear(@Param("idStation") int idStation, @Param("year") int year);
}
