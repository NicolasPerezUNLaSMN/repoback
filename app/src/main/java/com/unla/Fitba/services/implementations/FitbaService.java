package com.unla.Fitba.services.implementations;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import com.unla.Fitba.dtos.MeteogramDTO;
import com.unla.Fitba.dtos.MeteogramDataDTO;
import com.unla.Fitba.dtos.MeteogramDetailDTO;
import com.unla.Fitba.dtos.MeteogramInstantDTO;
import com.unla.Fitba.dtos.MeteogramMetaDTO;
import com.unla.Fitba.dtos.MeteogramNextDTO;
import com.unla.Fitba.dtos.MeteogramPropertiesDTO;
import com.unla.Fitba.dtos.MeteogramTimeseriesDTO;
import com.unla.Fitba.dtos.MeteogramUnitsDTO;
import com.unla.Fitba.dtos.StationDataDto;
import com.unla.Fitba.dtos.StationDto;
import com.unla.Fitba.dtos.StationWithStationDataDto;
import com.unla.Fitba.entities.Station;
import com.unla.Fitba.entities.StationsData;
import com.unla.Fitba.helpers.FunctionsHelper;
import com.unla.Fitba.services.IFitbaService;

@Service("fitbaService")
public class FitbaService implements IFitbaService {

	@Autowired
	private StationService stationService;

	@Autowired
	private StationsDataService stationsDataService;

	@Override
	public List<StationWithStationDataDto> getStationDataWithStation() {
		List<StationWithStationDataDto> stationsWithData = new ArrayList<StationWithStationDataDto>();

		List<Station> stations = stationService.findAll();

		stationsWithData = stations.stream().map(s -> getStationWithData(s)).collect(Collectors.toList());

		return stationsWithData;
	}

	@Override
	public List<StationDto> findAll() {
		List<StationDto> stations = new ArrayList<StationDto>();

		List<Station> list = stationService.findAll();

		stations = list.stream().map(station -> this.stationToStationDto(station)).collect(Collectors.toList());

		return stations;
	}

	@Override
	public StationDto findById(int station_id) {
		StationDto station = new StationDto();

		station = this.stationToStationDto(stationService.findById(station_id));

		return station;
	}

	@Override
	public StationDataDto findSummaryById(int station_id) {
		StationDataDto stationData = new StationDataDto();

		stationData = this.stationDataToStationDataDto(stationsDataService.findByIdStation(station_id));

		return stationData;
	}

	@Override
	public List<StationDataDto> findHistoryById(int station_id, LocalDate dateSince, LocalDate dateUntil, int minutes) {
		List<StationDataDto> stationData = new ArrayList<StationDataDto>();

		List<StationsData> datas = stationsDataService.findByIdStationAndDateBetween(station_id, dateSince, dateUntil);

		stationData = datas.stream().map(station -> this.stationDataToStationDataDto(station))
				.collect(Collectors.toList());

		return stationData;
	}

	@Override
	public List<StationDataDto> findHistoryByIdAndDateAndHour(int station_id, LocalDate dateSince, LocalDate dateUntil,
			LocalTime hourSince, LocalTime hourUntil, int minutes) {
		List<StationDataDto> stationData = new ArrayList<StationDataDto>();
		List<StationsData> datas = stationsDataService.findByIdStationBetweenDateAndHour(station_id, dateSince,
				hourSince, dateUntil, hourUntil);
		stationData = datas.stream().map(dato -> this.stationDataToStationDataDto(dato)).collect(Collectors.toList());
		return stationData;
	}

	public MeteogramDTO findMeteogramById(int station_id, int minutes) throws Exception {
		String lastDateSavedString = stationsDataService.findLastDateSaved(station_id);

		LocalDateTime lastDateSaved = LocalDateTime.parse(lastDateSavedString,
				DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

		LocalDate since = lastDateSaved.toLocalDate();

		LocalDate until = lastDateSaved.toLocalDate().minusDays(1);

		List<StationDataDto> datos = findHistoryByIdAndDateAndHour(station_id, until, since,
				lastDateSaved.toLocalTime(), lastDateSaved.toLocalTime(), 0);

		if (datos.isEmpty()) {
			throw new Exception("No hay datos para el meteograma de la estacion: " + station_id);
		}

		// Almacena los datos en un LinkedHashMap, donde la key es el dato con la primer
		// hora y el value es la lluvia acumulada
		LinkedHashMap<StationDataDto, Double> filteredData = new LinkedHashMap<>();

		int firtDataTimeHour = LocalTime.parse(datos.get(0).getTime()).getHour();

		boolean saved = false;

		for (StationDataDto dato : datos) {
			int hourData = LocalTime.parse(dato.getTime()).getHour();

			if ((firtDataTimeHour == hourData && !saved) || (hourData != firtDataTimeHour)) {

				firtDataTimeHour = hourData;

				filteredData.put(dato, 0.0);

				saved = true;
			}

			String hourString = (dato.getTime().split(":")[0]);

			// Suma la lluvia de los datos que tienen la misma hora
			for (Map.Entry<StationDataDto, Double> entry : filteredData.entrySet()) {
				if ((entry.getKey().getTime().split(":")[0]).equals(hourString)) {
					entry.setValue(entry.getValue() + dato.getRain());
					break;
				}
			}
		}

		List<MeteogramTimeseriesDTO> detalles = new ArrayList<>();

		for (Map.Entry<StationDataDto, Double> entry : filteredData.entrySet()) {
			entry.getKey().setTime((entry.getKey().getTime().split(":")[0]) + ":00");
			detalles.add(stationDataToMeteogramTimeseriesDTO(entry.getKey(), entry.getValue()));
		}

		MeteogramUnitsDTO meteogramaUnits = new MeteogramUnitsDTO();

		MeteogramMetaDTO meteogramaMeta = new MeteogramMetaDTO(meteogramaUnits);

		MeteogramPropertiesDTO meteogramaProperties = new MeteogramPropertiesDTO(meteogramaMeta, detalles);

		return new MeteogramDTO(meteogramaProperties);
	}

	private StationDto stationToStationDto(Station station) {
		StationDto stationDto = new StationDto(station.getId(), station.getName(),
				station.getReference(), station.getAddress(), station.getLongitude(), station.getLatitude(),
				station.getAltitude());
		return stationDto;
	}

	private StationDataDto stationDataToStationDataDto(StationsData stationData) {
		StationDataDto stationDataDto = new StationDataDto(stationData.getDate(), stationData.getTime().toString(),
				stationData.getTemperature(), stationData.getHumidity(), stationData.getDewPoint(),
				stationData.getWindSpeed(), stationData.getWindDirection(), stationData.getMaximumSpeed(),
				stationData.getMaximumDirection(), stationData.getThermalSensation(), stationData.getBar(),
				stationData.getRain(), stationData.getRainIntensity());
		return stationDataDto;
	}

	private MeteogramDetailDTO stationDataDtoToMeteogramDetailDTO(StationDataDto dato) {
		return new MeteogramDetailDTO(dato.getBar(), dato.getTemperature(),
				FunctionsHelper.ConverterWindDirectionStringToDegrees(dato.getWindDirection()), dato.getWindSpeed());
	}

	private MeteogramDetailDTO stationDataDtoToMeteogramDetailNextDTO(double acumulatedRain) {
		double roundedValue = Math.round(acumulatedRain * 100.0) / 100.0;
		return new MeteogramDetailDTO(roundedValue);
	}

	private StationWithStationDataDto getStationWithData(Station s) {
		StationWithStationDataDto stationWithData = new StationWithStationDataDto();
		StationsData stationDataAux = stationsDataService.findByIdStation(s.getId());
		if (stationDataAux != null) {
			stationWithData = new StationWithStationDataDto(this.stationDataToStationDataDto(stationDataAux),
					this.stationToStationDto(s));
		} else {
			stationWithData = new StationWithStationDataDto(null, this.stationToStationDto(s));
		}
		return stationWithData;
	}

	private MeteogramTimeseriesDTO stationDataToMeteogramTimeseriesDTO(StationDataDto dato, double acumulatedRain) {
		String fechayhora = dato.getDate().toString() + "T" + dato.getTime().toString() + "Z";
		MeteogramInstantDTO instantDTO = new MeteogramInstantDTO(stationDataDtoToMeteogramDetailDTO(dato));
		MeteogramNextDTO nextDTO = new MeteogramNextDTO(stationDataDtoToMeteogramDetailNextDTO(acumulatedRain));
		MeteogramDataDTO dataDTO = new MeteogramDataDTO(instantDTO, nextDTO);
		MeteogramTimeseriesDTO timeserie = new MeteogramTimeseriesDTO(fechayhora, dataDTO);
		return timeserie;
	}

}