package com.unla.Fitba.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor 
@Setter
@Getter
public class MeteogramUnitsDTO {
	private String air_pressure_at_sea_level = "hPa";
	private String air_temperature = "celcius";
	private String precipitation_amount = "mm";
	private String wind_from_direction = "degrees";
	private String wind_speed = "km/h";
}
