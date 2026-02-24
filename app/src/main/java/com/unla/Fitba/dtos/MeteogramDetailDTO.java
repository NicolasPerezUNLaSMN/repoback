package com.unla.Fitba.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor 
@Setter
@Getter
public class MeteogramDetailDTO {
	private double air_pressure_at_sea_level;
	private double air_temperature;
	private double precipitation_amount;
	private double wind_from_direction;
	private double wind_speed;
	
	public MeteogramDetailDTO(double air_pressure_at_sea_level, double air_temperature, double wind_from_direction,
			double wind_speed) {
		super();
		this.air_pressure_at_sea_level = air_pressure_at_sea_level;
		this.air_temperature = air_temperature;
		this.wind_from_direction = wind_from_direction;
		this.wind_speed = wind_speed;
	}

	public MeteogramDetailDTO(double precipitation_amount) {
		super();
		this.precipitation_amount = precipitation_amount;
	}
	
}
