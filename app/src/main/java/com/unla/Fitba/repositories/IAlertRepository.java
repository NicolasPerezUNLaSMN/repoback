package com.unla.Fitba.repositories;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.unla.Fitba.entities.Alert;
import com.unla.Fitba.entities.RainAlert;
import com.unla.Fitba.entities.WindAlert;

@Repository
public interface IAlertRepository extends JpaRepository<Alert, Serializable> {

	@Query(value = "select * from alerts a inner join winds_alert wa on a.id=wa.id where id_station=:idStation"
			+ " and  a.id_user=:idUser and wa.max_intensity=:maxIntensity and wa.min_intensity=:minIntensity and a.enabled=true", nativeQuery = true)
	WindAlert findAlertsByData(@Param("idStation") int idStation, @Param("idUser") int idUser,
			@Param("maxIntensity") double maxIntensity, @Param("minIntensity") double minIntensity);

	@Query(value = "select * from alerts a inner join rains_alert ra on a.id=ra.id where id_station=:idStation"
			+ " and  a.id_user=:idUser and ra.interval_minutes=:intervalMinutes and ra.millimeters=:millimiters and a.enabled=true", nativeQuery = true)
	RainAlert findAlertsByData(@Param("idStation") int idStation, @Param("idUser") int idUser,
			@Param("intervalMinutes") int intervalMinutes, @Param("millimiters") double millimiters);

	@Query(value = "select * from alerts a inner join winds_alert wa on a.id=wa.id where a.id_user=:idUser and a.enabled=true", nativeQuery = true)
	List<WindAlert> findWindAlertsByUser(@Param("idUser") int idUser);

	@Query(value = "select * from alerts a inner join rains_alert ra on a.id=ra.id where a.id_user=:idUser and a.enabled=true", nativeQuery = true)
	List<RainAlert> findRainAlertsByUser(@Param("idUser") int idUser);

	@Query(value = "select * from alerts a inner join rains_alert r on a.id=r.id where r.id=:id and a.enabled=true", nativeQuery = true)
	RainAlert rainAlertFindById(@Param("id") int id);

	@Query(value = "select * from alerts a inner join winds_alert w on a.id = w.id where w.id=:id and a.enabled=true", nativeQuery = true)
	Optional<WindAlert> windFindById(@Param("id") int id);

	@Procedure(name = "controlAlertas")
	void controlAlertas();

}
