package com.unla.Fitba.services.implementations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.dtos.AlertDto;
import com.unla.Fitba.dtos.AlertLogDto;
import com.unla.Fitba.entities.Alert;
import com.unla.Fitba.entities.AlertLog;
import com.unla.Fitba.entities.RainAlert;
import com.unla.Fitba.entities.WindAlert;
import com.unla.Fitba.repositories.IAlertLogRepository;
import com.unla.Fitba.repositories.IAlertRepository;
import com.unla.Fitba.services.IAlertLogService;
import com.unla.Fitba.services.IAlertService;

@Service("alertLogService")
public class AlertLogService implements IAlertLogService {

	@Autowired
	IAlertLogRepository alertLogRepository;

	@Autowired
	IAlertRepository alertRepository;

	@Autowired
	IAlertService alertService;

	/**
	 * Necesita el id de la alerta para generar el log
	 * busca si existe la alerta con ese id, si existe crea el alert log
	 * Exception: si la alerta con el id enviado no se encuentra en la base de datos
	 * return: alert log guardado
	 */
	@Override
	public AlertLog create(int idAlert) throws Exception {
		AlertLog alertLog = new AlertLog();
		RainAlert rain = alertRepository.rainAlertFindById(idAlert);
		alertLog.setAlert(rain);
		if (rain == null) {
			Optional<WindAlert> wind = alertRepository.windFindById(idAlert);
			if (wind.isEmpty())
				throw new Exception("la alerta con ese id no se encuentra en la base de datos");
			alertLog.setAlert(wind.get());
		}
		alertLog.setResolved(false);
		return alertLogRepository.save(alertLog);
	}

	@Override
	public List<AlertLogDto> findByAlertIdStateSinceTo(int idAlert, String state, LocalDate since, LocalDate to)
			throws Exception {
		List<AlertLog> logs;
		List<AlertLogDto> logsDto = new ArrayList<AlertLogDto>();
		if (!alertRepository.existsById(idAlert))
			throw new Exception("la alerta con ese id no se encuentra en la base de datos");
		if (state.equalsIgnoreCase("null")) {
			logs = alertLogRepository.findByAlertIdSinceTo(idAlert, since, to);
		} else {
			if (state.equalsIgnoreCase("true")) {
				logs = alertLogRepository.findByAlertIdStateSinceTo(idAlert, true, since, to);
			} else {
				if (state.equalsIgnoreCase("false")) {
					logs = alertLogRepository.findByAlertIdStateSinceTo(idAlert, false, since, to);
				} else {
					throw new Exception("Estado enviado incorrecto");
				}
			}
		}

		for (AlertLog alertLog : logs) {
			logsDto.add(passageAlertLogToAlertLogDto(alertLog.getAlert(), alertLog.getId(), alertLog.getTriggeredOn(),
					alertLog.isResolved(), alertLog.getResolvedAt()));
		}

		return logsDto;
	}

	private AlertLogDto passageAlertLogToAlertLogDto(Alert alert, int id, LocalDateTime triggeredOn, boolean resolved,
			LocalDateTime resolvedAt) {

		String type;
		if (alert instanceof RainAlert) {
			type = "LLUVIA";
		} else {
			type = "VIENTO";
		}
		AlertDto alertDto = alertService.passageAlertToAlertDto(alert.getId(), alert.getUser(), alert.getStation(),
				alert.getUsers(), type, alert.getLstDays(), alert.getLstStripe(), alert.getFrequency());
		AlertLogDto log = new AlertLogDto(alertDto, id, triggeredOn, resolved, false, resolvedAt, null);

		return log;
	}

	@Override
	public List<AlertLogDto> findBySentFalseAndSentAtIsNull() {
		List<AlertLog> logs = alertLogRepository.findAllBySentFalseAndSentAtIsNull();
		List<AlertLogDto> alertsLogsDtos = new ArrayList<AlertLogDto>();
		alertsLogsDtos = logs.stream().map(log -> passageAlertLogToAlertLogDto(log.getAlert(), log.getId(),
				log.getTriggeredOn(), log.isResolved(), log.getResolvedAt())).collect(Collectors.toList());
		return alertsLogsDtos;

	}

	@Override
	public AlertLog findById(int id) {
		return alertLogRepository.findById(id);
	}

	@Override
	public AlertLog save(AlertLog alertLog) {
		return alertLogRepository.save(alertLog);
	}
}
