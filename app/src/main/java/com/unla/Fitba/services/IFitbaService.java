package com.unla.Fitba.services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.unla.Fitba.dtos.MeteogramDTO;
import com.unla.Fitba.dtos.StationDataDto;
import com.unla.Fitba.dtos.StationDto;
import com.unla.Fitba.dtos.StationWithStationDataDto;

public interface IFitbaService {
	public List<StationDto> findAll();

	public StationDto findById(int station_id);

	public StationDataDto findSummaryById(int station_id);

	public List<StationDataDto> findHistoryById(int station_id, LocalDate dateSince, LocalDate dateUntil, int minutes);

	public List<StationDataDto> findHistoryByIdAndDateAndHour(int station_id, LocalDate dateSince, LocalDate dateUntil,
			LocalTime hourSince, LocalTime hourUntil, int minutes);

	public List<StationWithStationDataDto> getStationDataWithStation();

	public MeteogramDTO findMeteogramById(int station_id, int minutes) throws Exception;
}
