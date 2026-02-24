package com.unla.Fitba.controllers;

import static com.unla.Fitba.security.configuration.SecurityConfiguration.SECURITY_CONFIG_NAME;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unla.Fitba.dtos.UserMinseg;
import com.unla.Fitba.entities.Role;
import com.unla.Fitba.security.dtos.JwtDTO;
import com.unla.Fitba.security.dtos.LoginDTO;
import com.unla.Fitba.security.jwt.JwtProvider;
import com.unla.Fitba.services.IMinsegSoapClient;
import com.unla.Fitba.services.IRoleService;
import com.unla.Fitba.services.IUserService;
import com.unla.Fitba.util.Message;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/")
public class SecurityController {
	protected static final Logger logger = LogManager.getLogger(SecurityController.class);

	@Autowired
	AuthenticationManagerBuilder authenticationManagerBuilder;

	@Autowired
	IUserService userService;

	@Autowired
	IRoleService roleService;

	@Autowired
	JwtProvider jwtProvider;

	@Autowired
	IMinsegSoapClient minsegSoapClient;

	@Operation(summary = "Realizar ingreso al sistema")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Ingreso al sistema exitoso", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = JwtDTO.class)) }),
			@ApiResponse(responseCode = "400", description = "Los datos ingresados no son validos", content = @Content) })
	@PostMapping("/login")
	public ResponseEntity<Object> login(@Valid @RequestBody LoginDTO loginUser, BindingResult bindingResult) {

		if (loginUser.getUserToken() == null || loginUser.getUserToken().isBlank()) {
			return new ResponseEntity<>(new Message("Error, token de usuario inválido"), HttpStatus.BAD_REQUEST);
		}

		UserMinseg userMinseg = null;
		try {
			userMinseg = minsegSoapClient.validarUsuarioMinseg(loginUser.getUserToken());

		} catch (Exception e) {
			return new ResponseEntity<>(new Message(e.getMessage()), HttpStatus.BAD_REQUEST);
		}

		String userRole = userMinseg.getDescNivelAcceso();
		String username = userMinseg.getNomYApe();
		int idUser = userMinseg.getIdUsuario();

		Role role = roleService.checkAndInsertRole(userRole);

		try {
			JwtDTO jwtDto = userService.checkAndInsertUser(idUser, username, role);

			String jwt = jwtProvider.generateToken(username);

			jwtDto.setToken(jwt);

			logger.info("Metodo: userIdentification - El usuario inicio sesion correctamente - Usuario: " + username);

			return new ResponseEntity<>(jwtDto, HttpStatus.OK);

		} catch (Exception e) {
			logger.error("Metodo: login - Ocurrio un error cuando usuario iniciaba sesion: " + e.getMessage());
			return new ResponseEntity<>(new Message("Los datos ingresados no son validos"), HttpStatus.BAD_REQUEST);
		}
	}

	@Operation(summary = "pido mis datos al sistema")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Los datos son traidos con exito", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = JwtDTO.class)) }),
			@ApiResponse(responseCode = "400", description = "Los datos ingresados no son validos", content = @Content) })
	@GetMapping("/me")
	@SecurityRequirement(name = SECURITY_CONFIG_NAME)
	public ResponseEntity<Object> findMyData(HttpServletRequest request) {

		String tokenBearer = request.getHeader("Authorization");

		if (tokenBearer != null && tokenBearer.startsWith("Bearer")) {
			String token = tokenBearer.replace("Bearer", "");

			if (jwtProvider.validateToken(token)) {
				try {
					String username = jwtProvider.getUserNameFromToken(token);
					JwtDTO jwtDto = userService.userIdentification(token, username);
					return new ResponseEntity<>(jwtDto, HttpStatus.OK);
				} catch (Exception e) {
					logger.error("Metodo: findMyData - Ocurrio un error al buscar la informacion del usuario: "
							+ e.getMessage());
					return new ResponseEntity<>(new Message("Los datos ingresados no son validos"),
							HttpStatus.BAD_REQUEST);
				}
			}
		}

		return new ResponseEntity<>(new Message("Token ingresado no son valido"), HttpStatus.BAD_REQUEST);
	}

}
