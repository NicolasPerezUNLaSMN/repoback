package com.unla.Fitba.dtos;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
public class RainAlertVariableDto {
	
	@JsonProperty("id_alert")
	private int idAlert;
	
	@JsonProperty("user")
	private UserDTO user;	
	
	@JsonProperty("users")
	private List<UserDTO> users = new ArrayList<UserDTO>();
	
	@JsonProperty("station")
	private StationDto station;
	
	@JsonProperty("type")
	private String type;
	
	@JsonProperty("millimeters")
	private double millimeters;
	
	@JsonProperty("interval_minutes")
	private int intervalMinutes;
	
	@JsonProperty("variable")
	private VariableDto variableDto;
	
	@JsonProperty("lst_days")
	private List<String> lstDays;
	
	@JsonProperty("lst_stripe")
	private List<String> lstStripe;
	
	@JsonProperty("frequency")
	private FrequencyDTO frequency;
	
}
