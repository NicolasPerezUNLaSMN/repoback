package com.unla.Fitba.controllers;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unla.Fitba.dtos.StationDto;
import com.unla.Fitba.entities.Message;
import com.unla.Fitba.repositories.IMessageRepository;

import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/weather")
public class WeatherDataController {

    protected static final Logger logger = LogManager.getLogger(WeatherDataController.class);

    @Autowired
    private IMessageRepository messageRepository;

    @Operation(summary = "Inserta el mesaje de una estación meteorológica")
    @ApiResponse(responseCode = "200", description = "Data recibida", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = StationDto.class)) })
    @ApiResponse(responseCode = "400", description = "Error en los datos proporcionados")
    @PostMapping("/data")
    public ResponseEntity<String> saveMessage(@RequestBody Message message) {

        if (message == null) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Mensaje null");
        }

        Message auxMessage = messageRepository.save(message);

        if (auxMessage != null) {

            return ResponseEntity.ok("Mensaje Insertado");
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al guardar mensaje" + message);
    }

}