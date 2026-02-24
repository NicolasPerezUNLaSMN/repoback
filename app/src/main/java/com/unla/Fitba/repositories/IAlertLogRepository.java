package com.unla.Fitba.repositories;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.unla.Fitba.entities.AlertLog;

@Repository
public interface IAlertLogRepository extends JpaRepository<AlertLog, Serializable> {

	@Query(value = "select * from alerts_log l inner join alerts a on l.id_alert=a.id where id_alert=:idAlert"
			+ " and l.resolved=:state and l.triggered_on between :since and :to", nativeQuery = true)
	List<AlertLog> findByAlertIdStateSinceTo(@Param("idAlert") int idAlert, @Param("state") boolean state,
			@Param("since") LocalDate since, @Param("to") LocalDate to);

	@Query(value = "select * from alerts_log l inner join alerts a on l.id_alert=a.id where id_alert=:idAlert"
			+ " and l.triggered_on between :since and :to", nativeQuery = true)
	List<AlertLog> findByAlertIdSinceTo(@Param("idAlert") int idAlert, @Param("since") LocalDate since,
			@Param("to") LocalDate to);

	List<AlertLog> findAllBySentFalseAndSentAtIsNull();

	public AlertLog findById(int id);

}
