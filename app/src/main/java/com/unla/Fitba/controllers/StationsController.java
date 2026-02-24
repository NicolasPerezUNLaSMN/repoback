package com.unla.Fitba.controllers;

import static com.unla.Fitba.security.configuration.SecurityConfiguration.SECURITY_CONFIG_NAME;

import java.io.IOException;
import java.net.MalformedURLException;
import java.time.LocalDate;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.unla.Fitba.dtos.HistoryDTO;
import com.unla.Fitba.dtos.MeteogramDTO;
import com.unla.Fitba.dtos.StationDataDto;
import com.unla.Fitba.dtos.StationDto;
import com.unla.Fitba.dtos.StationNewDTO;
import com.unla.Fitba.dtos.StationWithStationDataDto;
import com.unla.Fitba.entities.Station;
import com.unla.Fitba.services.IFitbaService;
import com.unla.Fitba.services.IHistoryService;
import com.unla.Fitba.services.IStationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/stations")
@SecurityRequirement(name = SECURITY_CONFIG_NAME)
public class StationsController {

	protected static final Logger logger = LogManager.getLogger(SecurityController.class);

	@Autowired
	private IFitbaService fitbaService;
	@Autowired
	private IHistoryService historyService;
	@Autowired
	private IStationService stationService;

	@Operation(summary = "Listar todos las estaciones con sus datos")
	@ApiResponse(responseCode = "200", description = "Se traen las estaciones exitosamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StationDto.class))))
	@GetMapping
	public ResponseEntity<List<StationDto>> getStations()
			throws StreamReadException, DatabindException, MalformedURLException, IOException {
		return ResponseEntity.ok().body(fitbaService.findAll());
	}

	@Operation(summary = "Listar las estacion identificada por el id")
	@ApiResponse(responseCode = "200", description = "Se trae la estacion exitosamente", content = {
			@Content(mediaType = "application/json", schema = @Schema(implementation = StationDto.class)) })
	@GetMapping("/{station_id}")
	public ResponseEntity<StationDto> getStation(
			@Parameter(description = "id identificador de la estacion") @PathVariable("station_id") int station_id)
			throws StreamReadException, DatabindException, MalformedURLException, IOException {
		return ResponseEntity.ok().body(fitbaService.findById(station_id));
	}

	@Operation(summary = "Trae el resumen de datos captados por la estacion identificada por el id")
	@ApiResponse(responseCode = "200", description = "Se trae el resumen de datos de la estacion exitosamente", content = {
			@Content(mediaType = "application/json", schema = @Schema(implementation = StationDataDto.class)) })
	@GetMapping("/{station_id}/summary")
	public ResponseEntity<Object> getStationSummary(
			@Parameter(description = "id identificador de la estacion") @PathVariable("station_id") int station_id)
			throws StreamReadException, DatabindException, MalformedURLException, IOException {

		try {
			return ResponseEntity.ok().body(fitbaService.findSummaryById(station_id));

		} catch (Exception e) {
			logger.error("Metodo: getStationSummary - Ocurrio un procesar la estacion " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al procesar la estación " + station_id);
		}
	}

	@Operation(summary = "Trae todos los datos captados por la estacion identificada por el id dentro de un intervalo de tiempo")
	@ApiResponse(responseCode = "200", description = "Se trae el resumen de datos de la estacion exitosamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StationDataDto.class))))
	@GetMapping("/{station_id}/history/{dateSince}/{dateUntil}/{minutes}")
	public ResponseEntity<List<StationDataDto>> getStationHistory(
			@Parameter(description = "id identificador de la estacion") @PathVariable("station_id") int station_id,
			@Parameter(description = "dateSince dia del que se quiere empezar a traer los datos") @PathVariable("dateSince") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dateSince,
			@Parameter(description = "dateUtil dia hasta que se quiere traer los datos") @PathVariable("dateUntil") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dateUntil,
			@Parameter(description = "minutes, intervalo de tiempo entre cada lista de datos captados") @PathVariable("minutes") int minutes)
			throws StreamReadException, DatabindException, MalformedURLException, IOException {
		return ResponseEntity.ok().body(fitbaService.findHistoryById(station_id, dateSince, dateUntil, minutes));
	}

	@Operation(summary = "Devuelve Datos formato Meteograma por la estacion identificada por el id de las ultimas 24 horas")
	@ApiResponse(responseCode = "200", description = "Devuelve Meteograma de la estacion exitosamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StationDataDto.class))))
	@GetMapping("/{station_id}/meteogram/{minutes}")
	public ResponseEntity<?> getStationMeteogram(
			@Parameter(description = "id identificador de la estacion") @PathVariable("station_id") int station_id,
			@Parameter(description = "minutes, intervalo de tiempo entre cada lista de datos captados") @PathVariable("minutes") int minutes)
			throws StreamReadException, DatabindException, MalformedURLException, IOException {
		try {
			MeteogramDTO meteogram = fitbaService.findMeteogramById(station_id, minutes);

			return ResponseEntity.ok().body(meteogram);
		} catch (Exception e) {
			System.out.println(e);
			logger.error("Metodo: findMeteogramById - Ocurrio un error al procesar los datos para el meteograma: "
					+ e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}

	@Operation(summary = "Trae las lista de ultimos datos captados por todas las estaciones")
	@ApiResponse(responseCode = "200", description = "Se trae los datos de las estaciones exitosamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StationWithStationDataDto.class))))
	@GetMapping("/info")
	public ResponseEntity<List<StationWithStationDataDto>> getStationsHomePage()
			throws StreamReadException, DatabindException, MalformedURLException, IOException {
		return ResponseEntity.ok().body(fitbaService.getStationDataWithStation());
	}

	@Operation(summary = "Devuelve Datos formato Historicos por la estacion identificada por el id y el anio")
	@ApiResponse(responseCode = "200", description = "Devuelve Meteograma de la estacion exitosamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StationDataDto.class))))
	@GetMapping("/{station_id}/history/{year}")
	public ResponseEntity<HistoryDTO> getStationHistory(
			@Parameter(description = "id identificador de la estacion") @PathVariable("station_id") int station_id,
			@Parameter(description = "anios, intervalo de tiempo") @PathVariable("year") int year)
			throws StreamReadException, DatabindException, MalformedURLException, IOException {
		return ResponseEntity.ok().body(historyService.findHistoryByIdStationAndYear(station_id, year));
	}

	@Operation(summary = "Crear una nueva estación")
	@ApiResponse(responseCode = "201", description = "Estación creada exitosamente", content = {
			@Content(mediaType = "application/json", schema = @Schema(implementation = StationDto.class)) })
	@ApiResponse(responseCode = "400", description = "Error en los datos proporcionados")
	@PostMapping("/new")
	public ResponseEntity<?> createStation(@RequestBody StationNewDTO stationDto) {
		try {
			Station createdStation = stationService.createStation(stationDto);
			if (createdStation != null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(true);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body("Error al crear la estación: datos inválidos o nulos");
			}
		} catch (Exception e) {
			logger.error("Error al crear la estación: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al crear la estación: " + e.getMessage());
		}
	}
}
