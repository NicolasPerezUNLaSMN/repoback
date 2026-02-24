package com.unla.Fitba.repositories;

import java.io.Serializable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.unla.Fitba.entities.HistoryPrecipitation;

public interface IHistoryPrecipitationRepository extends JpaRepository<HistoryPrecipitation, Serializable> {

	@Query(value = "select * from history_precipitation h where h.id_station=:idStation and h.year=:year", nativeQuery = true)
	HistoryPrecipitation findByIdStationAndYear(@Param("idStation") int idStation, @Param("year") int year);
}
