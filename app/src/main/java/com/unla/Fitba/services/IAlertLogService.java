package com.unla.Fitba.services;

import java.time.LocalDate;
import java.util.List;

import com.unla.Fitba.dtos.AlertLogDto;
import com.unla.Fitba.entities.AlertLog;

public interface IAlertLogService {

	public AlertLog create(int idAlert) throws Exception;

	public List<AlertLogDto> findByAlertIdStateSinceTo(int idAlert, String state, LocalDate since, LocalDate to) throws Exception;

	public List<AlertLogDto> findBySentFalseAndSentAtIsNull();

	public AlertLog findById(int id);

	public AlertLog save(AlertLog alertLog);
}
