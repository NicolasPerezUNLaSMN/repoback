package com.unla.Fitba.dtos;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor 
@AllArgsConstructor
@Setter
@Getter
public class WindAlertDto extends AlertDto{

	@JsonProperty("min_intensity")
	private double minIntensity;

	@JsonProperty("max_intensity")
	private double maxIntensity;

	@JsonProperty("lst_direction")
	private List<String> lstDirection;

	@JsonProperty("amount")
	private int amount;

	public WindAlertDto(int id,UserDTO user, Set<UserDTO> users, StationDto station, String type, double minIntensity, double maxIntensity,
			int amount, List<String> lstDays, List<String> lstStripe, FrequencyDTO frequency) {
		super(id, user, users, station, type, lstDays, lstStripe,frequency);
		this.minIntensity = minIntensity;
		this.maxIntensity = maxIntensity;
		this.amount = amount;
	}	
	
}
