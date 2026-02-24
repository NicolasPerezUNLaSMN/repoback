package com.unla.Fitba.services.implementations;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.dtos.StationDto;
import com.unla.Fitba.dtos.StationNewDTO;
import com.unla.Fitba.entities.Station;
import com.unla.Fitba.repositories.IStationRepository;
import com.unla.Fitba.services.IStationService;

@Service("StationService")
public class StationService implements IStationService {

	protected static final Logger logger = LogManager.getLogger(StationService.class);

	@Autowired
	private IStationRepository stationRepository;

	@Override
	public List<Station> findAll() {
		return stationRepository.findAll();
	}

	@Override
	public Station findById(int station_id) {
		return stationRepository.findById(station_id);
	}

	public StationDto passageStationToStationDto(String name, String reference, String address,
			double longitude, double latitude, double altitude) {
		StationDto stationDto = new StationDto(name, reference, address, longitude, latitude, altitude);
		return stationDto;
	}

	private Station passageStationDtoToStation(StationNewDTO stationDto) {
		Station station = new Station();
		station.setName(stationDto.getName());
		station.setReference(stationDto.getReference());
		station.setAddress(stationDto.getAddress());
		station.setLongitude(stationDto.getLongitude());
		station.setLatitude(stationDto.getLatitude());
		station.setAltitude(stationDto.getAltitude());
		station.setEnabled(true);
		return station;
	}

	@Override
	public Station createStation(StationNewDTO stationDto) {
		if (stationDto == null) {
			logger.error("Error al crear la estación: stationDto es nulo");
			return null;
		}
		try {
			return stationRepository.save(passageStationDtoToStation(stationDto));
		} catch (Exception e) {
			logger.error("Error al crear la estación: " + e.getMessage());
			return null;
		}
	}

}
