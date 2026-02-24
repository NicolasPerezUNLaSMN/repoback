package com.unla.Fitba.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor 
@AllArgsConstructor
@Setter
@Getter
public class WindAlertVariableDto {
	
	@JsonProperty("alert_id")
	private int alertId;

	@JsonProperty("lst_days")
	private List<String> lstDays;
	
	@JsonProperty("lst_stripe")
	private List<String> lstStripe;
	
	@JsonProperty("user")
	private UserDTO user;
	
	@JsonProperty("lst_direction")
	private List<String> lstDirection;
	
	@JsonProperty("users")
	private List<UserDTO> users;
	
	@JsonProperty("min_intensity")
	private double minIntensity;
	
	@JsonProperty("max_intensity")
	private double maxIntensity;
	
	@JsonProperty("station")
	private StationDto station;
	
	@JsonProperty("variable")
	private VariableDto variableDto;
	
	@JsonProperty("frequency")
	private FrequencyDTO frequency;
	
}
