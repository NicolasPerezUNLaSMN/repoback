package com.unla.Fitba.services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.unla.Fitba.entities.StationsData;

public interface IStationDataService {
	public StationsData findByIdStation(int station_id);

	public List<StationsData> findByIdStationAndDateBetween(int station_id, LocalDate dateSince, LocalDate dateUntil);

	public List<StationsData> findByIdStationBetweenDateAndHour(int station_id, LocalDate dateSince,
			LocalTime hourSince, LocalDate dateUntil, LocalTime hourUntil);

}
