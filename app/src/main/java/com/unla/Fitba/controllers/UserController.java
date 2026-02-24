package com.unla.Fitba.controllers;

import static com.unla.Fitba.security.configuration.SecurityConfiguration.SECURITY_CONFIG_NAME;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unla.Fitba.services.IUserService;
import com.unla.Fitba.dtos.EmailUpdateDTO;
import com.unla.Fitba.dtos.UserDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/users")
@SecurityRequirement(name = SECURITY_CONFIG_NAME)
public class UserController {

	protected static final Logger logger = LogManager.getLogger(SecurityController.class);

	@Autowired
	private IUserService userService;

	@Operation(summary = "Listar todos los usuarios activos")
	@ApiResponse(responseCode = "200", description = "Se traen todos los usuarios exitosamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = UserDTO.class))))
	@GetMapping("/list/activated")
	public ResponseEntity<List<UserDTO>> findAllActivated() {
		return ResponseEntity.ok().body(userService.findAll());
	}

	@Operation(summary = "Actualiza el email de un usuario")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Actualiza el usuario", content = @Content),
			@ApiResponse(responseCode = "400", description = "Los datos ingresados en el cuerpo de la consulta son invalidos", content = @Content) })
	@PutMapping("/{id_user}/email")
	public ResponseEntity<Object> updateEmail(@Parameter() @PathVariable("id_user") int id,
			@RequestBody EmailUpdateDTO email) {
		try {
			if (email == null || email.getEmail().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El email ingresado no es valido.");
			}
			boolean isUpdated = userService.updateEmail(id, email.getEmail());
			if (isUpdated) {
				return ResponseEntity.status(HttpStatus.OK).body("Actualizado exitosamente.");
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al actualizar el email.");
			}
		} catch (Exception e) {
			logger.error("Metodo: updateEmail - Error al actualizar el email de un usuario: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al actualizar el email:" + e.getMessage());
		}
	}

}
