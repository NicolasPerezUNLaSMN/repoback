package com.unla.Fitba.repositories;

import java.io.Serializable;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.unla.Fitba.entities.Station;

@Repository
public interface IStationRepository extends JpaRepository<Station, Serializable> {
	@Query(value = "select * from stations s where s.enabled = true", nativeQuery = true)
	List<Station> findAll();

	Station findById(int station_id);

	@Query(value = "select * from stations s where s.name=:name", nativeQuery = true)
	Station findByName(String name);
}
