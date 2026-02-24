package com.unla.Fitba.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.unla.Fitba.entities.Station;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@AllArgsConstructor
@NoArgsConstructor 
@Setter
@Getter
@ToString
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class StationsRawDataDTO {
	
	private int id;
	
	private double bar;

	private LocalDate date;

	private double dewPoint;

	private boolean enabled;

	private double humidity;

	private String maximumDirection;

	private double maximumSpeed;

	private double rain;

	private double rainIntensity;

	private double temperature;

	private double thermalSensation;

	private LocalTime time;

	private String windDirection;

	private double windSpeed;
	
	private Station station;

	private LocalDateTime processedAt;

	private String errorDescription;

	private boolean processed;
	
}
