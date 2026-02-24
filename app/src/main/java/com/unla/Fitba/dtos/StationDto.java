package com.unla.Fitba.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class StationDto {

	@JsonProperty("id")
	private int id;

	@JsonProperty("nombre")
	private String name;

	@JsonProperty("referencia")
	private String reference;

	@JsonProperty("direccion")
	private String address;

	@JsonProperty("longitud")
	private double longitude;

	@JsonProperty("latitud")
	private double latitude;

	@JsonProperty("altura")
	private double altitude;

	public StationDto(String name, String reference, String address, double longitude, double latitude,
			double altitude) {
		super();
		this.name = name;
		this.reference = reference;
		this.address = address;
		this.longitude = longitude;
		this.latitude = latitude;
		this.altitude = altitude;
	}

}
