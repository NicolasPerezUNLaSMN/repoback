package com.unla.Fitba.dtos;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class StationDataDto {

	@JsonFormat(pattern = "dd-MM-yyyy")
	@JsonProperty("fecha")
	private LocalDate date;

	@JsonProperty("hora")
	private String time;

	@JsonProperty("temp_ext")
	private double temperature;

	@JsonProperty("hum_ext")
	private double humidity;

	@JsonProperty("pto_rocio")
	private double dewPoint;

	@JsonProperty("vel_viento")
	private double windSpeed;

	@JsonProperty("dir_viento")
	private String windDirection;

	@JsonProperty("vel_max")
	private double maximumSpeed;

	@JsonProperty("dir_max")
	private String maximumDirection;

	@JsonProperty("sens_term")
	private double thermalSensation;

	@JsonProperty("bar")
	private double bar;

	@JsonProperty("lluvia")
	private double rain;

	@JsonProperty("int_lluvia")
	private double rainIntensity;

}
