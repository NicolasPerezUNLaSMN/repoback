package com.unla.Fitba.services;

import java.util.List;

import com.unla.Fitba.entities.Station;
import com.unla.Fitba.dtos.StationNewDTO;

public interface IStationService {
	public List<Station> findAll();

	public Station findById(int station_id);

	public Station createStation(StationNewDTO stationDto);
}
