package com.unla.Fitba.services.implementations;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.entities.StationsData;

import com.unla.Fitba.repositories.IStationsDataRepository;
import com.unla.Fitba.services.IStationDataService;

@Service("StationsServiceService")
public class StationsDataService implements IStationDataService {

	protected static final Logger logger = LogManager.getLogger(StationsDataService.class);

	@Autowired
	private IStationsDataRepository stationsDataRepository;

	@Override
	public StationsData findByIdStation(int station_id) {
		return stationsDataRepository.findTopByStationIdOrderByUpdatedAtDesc(station_id);
	}

	@Override
	public List<StationsData> findByIdStationAndDateBetween(int station_id, LocalDate dateSince, LocalDate dateUntil) {
		return stationsDataRepository.findAllByStationIdAndDateBetween(station_id, dateSince, dateUntil);
	}

	@Override
	public List<StationsData> findByIdStationBetweenDateAndHour(int station_id, LocalDate dateSince,
			LocalTime hourSince, LocalDate dateUntil, LocalTime hourUntil) {
		return stationsDataRepository.findAllByStationIdAndBetweenDateAndHour(station_id, dateSince, hourSince,
				dateUntil, hourUntil);
	}

	public String findLastDateSaved(int station_id) {
		return stationsDataRepository.findLastDateSaved(station_id);
	}

}
