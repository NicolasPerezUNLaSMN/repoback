package com.unla.Fitba.controllers;

import static com.unla.Fitba.security.configuration.SecurityConfiguration.SECURITY_CONFIG_NAME;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unla.Fitba.dtos.FrequencyDTO;
import com.unla.Fitba.dtos.FrequencyNewDTO;
import com.unla.Fitba.services.IFrequencyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/frequency")
@SecurityRequirement(name = SECURITY_CONFIG_NAME)
public class FrequencyController {

	@Autowired
	private IFrequencyService frequencyService;

	protected static final Logger logger = LogManager.getLogger(SecurityController.class);

	@Operation(summary = "Crear una nueva frecuencia")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Creado exitosamente", content = @Content),
			@ApiResponse(responseCode = "400", description = "La frecuencia no pudo ser creado por problemas en la inserccion a la base de datos", content = @Content) })
	@PreAuthorize("hasAuthority('admin')")
	@PostMapping("/new")
	public ResponseEntity<Object> newFrequency(@RequestBody FrequencyNewDTO newFrequency) {
		try {
			frequencyService.insert(newFrequency);
			return ResponseEntity.status(HttpStatus.CREATED).body("Frecuencia creada exitosamente");
		} catch (Exception e) {
			logger.error("Metodo: newFrequency - Ocurrio un error al crear una nueva frecuencia: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al crear el usuario, " + e.getMessage());
		}
	}

	@Operation(summary = "Listar todas las frecuencias")
	@ApiResponse(responseCode = "200", description = "Se traen todas las frecuencias", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = FrequencyDTO.class))))
	@PreAuthorize("hasAuthority('admin')")
	@GetMapping("/list")
	public ResponseEntity<List<FrequencyDTO>> findAll() {
		return ResponseEntity.ok().body(frequencyService.findAll());
	}

	@Operation(summary = "Actualiza una frecuencia identificado por el id con los datos de cuerpo de la consulta")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Actualiza la frecuencia", content = @Content),
			@ApiResponse(responseCode = "400", description = "Los datos ingresados en el cuerpo de la consulta son invalidos", content = @Content) })
	@PreAuthorize("hasAuthority('admin')")
	@PutMapping("/update/{id_frequency}")
	public ResponseEntity<Object> update(
			@Parameter(description = "id identificador de la frecuencia") @PathVariable("id_frequency") int id,
			@RequestBody FrequencyDTO updateFrequency) {
		try {
			if (updateFrequency.getId() != id) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body("El id de la frecuencia no coincide con el del path");
			}
			return ResponseEntity.status(HttpStatus.OK).body(frequencyService.update(updateFrequency));
		} catch (Exception e) {
			logger.error("Metodo: update - Ocurrio un error al actualizar un frecuencia: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("No se pudo guardar la frecuencia, " + e.getMessage());
		}
	}
}
