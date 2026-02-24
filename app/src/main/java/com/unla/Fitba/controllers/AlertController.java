package com.unla.Fitba.controllers;

import static com.unla.Fitba.security.configuration.SecurityConfiguration.SECURITY_CONFIG_NAME;

import java.time.LocalDate;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unla.Fitba.dtos.AlertDto;
import com.unla.Fitba.dtos.RainAlertDto;
import com.unla.Fitba.dtos.RainAlertNewDto;
import com.unla.Fitba.dtos.RainAlertVariableDto;
import com.unla.Fitba.dtos.VariableDto;
import com.unla.Fitba.dtos.WindAlertDto;
import com.unla.Fitba.dtos.WindAlertNewDto;
import com.unla.Fitba.services.IAlertLogService;
import com.unla.Fitba.services.IAlertService;
import com.unla.Fitba.services.IVariableService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/alerts")
@SecurityRequirement(name = SECURITY_CONFIG_NAME)
public class AlertController {

	protected static final Logger logger = LogManager.getLogger(SecurityController.class);

	@Autowired
	private IVariableService variableService;

	@Autowired
	private IAlertService alertService;

	@Autowired
	private IAlertLogService alertLogService;

	@Operation(summary = "Trae los datos de la variable rain")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Se trae la variable rain exitosamente", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = VariableDto.class)) }),
			@ApiResponse(responseCode = "404", description = "La variable rain no pudo ser encontrado en la base de datos", content = @Content) })
	@GetMapping("/rain")
	public ResponseEntity<Object> getRain() {
		try {
			return ResponseEntity.status(HttpStatus.OK).body(variableService.getRain());
		} catch (Exception e) {
			logger.error("Metodo: getRain - Ocurrio un error al traer la variable de lluvia: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	@Operation(summary = "Trae los datos de la variable windspeed")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Se trae la variable wind exitosamente", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = VariableDto.class)) }),
			@ApiResponse(responseCode = "404", description = "La variable windspeed no pudo ser encontrado en la base de datos", content = @Content) })
	@GetMapping("/windspeed")
	public ResponseEntity<Object> getWind() {
		try {
			return ResponseEntity.status(HttpStatus.OK).body(variableService.getWindSpeed());
		} catch (Exception e) {
			logger.error("Metodo: getWind - Ocurrio un error al traer la variable de viento: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	@Operation(summary = "Crear una nueva alerta de lluvia")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Creado exitosamente", content = @Content),
			@ApiResponse(responseCode = "400", description = "la alerta de lluvia no se pudo crear por problemas en la inserccion a la base de datos", content = @Content) })
	@PostMapping("/rain/new")
	public ResponseEntity<Object> newAlertRain(@RequestBody RainAlertNewDto newAlert) {
		try {
			alertService.insertRainAlert(newAlert);
			return ResponseEntity.status(HttpStatus.CREATED).body("Alerta de lluvia creado exitosamente");
		} catch (Exception e) {
			logger.error("Metodo: newAlertRain + Ocurrio un error al crear una alerta de lluvia: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Error al crear una alerta de lluvia, " + e.getMessage());
		}
	}

	@Operation(summary = "Crear una nueva alerta de viento")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Creado exitosamente", content = @Content),
			@ApiResponse(responseCode = "400", description = "la alerta de viento no se pudo crear por problemas en la inserccion a la base de datos", content = @Content) })
	@PostMapping("/wind/new")
	public ResponseEntity<Object> newWindAlert(@RequestBody WindAlertNewDto newAlert) {
		try {
			alertService.insertWindAlert(newAlert);
			return ResponseEntity.status(HttpStatus.CREATED).body("Alerta de viento creado exitosamente");
		} catch (Exception e) {
			logger.error("Metodo: newWindAlert - Ocurrio un error al crear un alerta de viento: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Error al crear una alerta de viento, " + e.getMessage());
		}
	}

	@Operation(summary = "Trae una alerta identificado por id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Trae la alerta de forma exitosa", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = RainAlertDto.class)) }),
			@ApiResponse(responseCode = "404", description = "la alerta no pudo ser encontrado en la base de datos", content = @Content) })
	@GetMapping("/rain/{id_alert}")
	public ResponseEntity<Object> findById(
			@Parameter(description = "id identificador de la alerta") @PathVariable("id_alert") int id) {
		try {
			RainAlertVariableDto alert = alertService.findById(id);
			return ResponseEntity.status(HttpStatus.OK).body(alert);
		} catch (Exception e) {
			logger.error("Metodo: findById - Ocurrio un error al traer una alerta de lluvia: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Alerta de lluvia no encontrada");
		}
	}

	@Operation(summary = "Trae una alerta de viento en base a un id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Se envia la alerta viento con ese id", content = @Content),
			@ApiResponse(responseCode = "404", description = "la alerta de viento no se encuentra en la base de datos", content = @Content) })
	@GetMapping("/wind/{id_alert}")
	public ResponseEntity<Object> windFindById(
			@Parameter(description = "id identificador de la alerta wind") @PathVariable("id_alert") int id) {
		try {
			return ResponseEntity.status(HttpStatus.OK).body(alertService.windFindById(id));
		} catch (Exception e) {
			logger.error("Metodo: windFindById - Ocurrio un error al traer una alerta de viento: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	@Operation(summary = "Actualiza una alerta de viento")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Actualizado exitosamente", content = @Content),
			@ApiResponse(responseCode = "404", description = "la alerta de viento no se pudo actualizar por problemas en la inserccion a la base de datos", content = @Content) })
	@PutMapping("/wind/{id_alert}")
	public ResponseEntity<Object> updateWindById(
			@Parameter(description = "id identificador de la alerta wind") @PathVariable("id_alert") int id,
			@RequestBody WindAlertDto updateAlert) {
		try {
			return ResponseEntity.status(HttpStatus.OK).body(alertService.updateWindAlert(updateAlert, id));
		} catch (Exception e) {
			logger.error(
					"Metodo: updateWindById - Ocurrio un error al actualizar una alerta de viento: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	@Operation(summary = "Actualiza una alerta de lluvia")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Actualizado exitosamente", content = @Content),
			@ApiResponse(responseCode = "404", description = "la alerta de lluvia no se pudo actualizar por problemas en la inserccion a la base de datos", content = @Content) })
	@PutMapping("/rain/{id_alert}")
	public ResponseEntity<Object> updateRainById(
			@Parameter(description = "id identificador de la alerta rain") @PathVariable("id_alert") int id,
			@RequestBody RainAlertDto updateAlert) {
		try {
			return ResponseEntity.status(HttpStatus.OK).body(alertService.updateRainAlert(updateAlert, id));
		} catch (Exception e) {
			logger.error(
					"Metodo: updateRainById - Ocurrio un error al actualizar una alerta de lluvia: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	@Operation(summary = "Traer alertas por usuario")
	@ApiResponse(responseCode = "200", description = "Se traen todas las alertas del usuario exitosamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AlertDto.class))))
	@GetMapping("/users/{id_user}")
	public ResponseEntity<List<AlertDto>> findByUserId(
			@Parameter(description = "id identificador del usuario") @PathVariable("id_user") int id) {
		return ResponseEntity.ok().body(alertService.findByUser(id));
	}

	@Operation(summary = "Traer logs de alertas por el id Alerta, segun el estado y desde hasta una fecha")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Se traen todos los logs de la alerta existosamente", content = @Content),
			@ApiResponse(responseCode = "404", description = "La alerta no se encuentra en la base de datos", content = @Content) })
	@GetMapping("/logs/{id_alert}/{state}/{since}/{to}")
	public ResponseEntity<Object> findAlertLogByAlertIdStateSinceTo(
			@Parameter(description = "id identificador de la alerta") @PathVariable("id_alert") int idAlert,
			@Parameter(description = "Estado de resuelto del log de la alerta") @PathVariable("state") String state,
			@Parameter(description = "Fecha desde cuando traer los logs de la alerta") @PathVariable("since") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate since,
			@Parameter(description = "Fecha hasta cuando traer los logs de la alerta") @PathVariable("to") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate to) {
		try {
			return ResponseEntity.ok().body(alertLogService.findByAlertIdStateSinceTo(idAlert, state, since, to));
		} catch (Exception e) {
			logger.error(
					"Metodo: findAlertLogByAlertIdStateSinceTo - Ocurrio un error al traer los disparos de la alerta: "
							+ e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}

	}

	@Operation(summary = "Elimina la alerta identificada por id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Se elimino correctamente la alerta", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = VariableDto.class)) }),
			@ApiResponse(responseCode = "404", description = "La alerta no pudo ser encontrado en la base de datos", content = @Content) })
	@DeleteMapping("/delete/{id_alert}")
	public ResponseEntity<Object> deleteAlert(
			@Parameter(description = "id identificador de la alerta") @PathVariable("id_alert") int id) {
		boolean removed;
		String info = "";
		HttpStatus status = HttpStatus.NOT_FOUND;
		try {
			removed = alertService.deleteAlert(id);
			if (removed) {
				info = "Se elimino correctamente la alerta";
				status = HttpStatus.OK;
			} else {
				info = "La alerta no pudo ser encontrado en la base de datos";

			}
		} catch (Exception e) {
			logger.error("Metodo: deleteAlert - Ocurrio un error al eliminar la alerta: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
		return ResponseEntity.status(status).body(info);
	}

}
