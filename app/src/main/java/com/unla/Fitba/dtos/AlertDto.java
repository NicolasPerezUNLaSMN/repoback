package com.unla.Fitba.dtos;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor 
@Setter
@Getter
@AllArgsConstructor
public class AlertDto{
	
	@JsonProperty("id")
	protected int id;	

	@JsonProperty("user")
	protected UserDTO user;	
	
	@JsonProperty("users")
	protected Set<UserDTO> users = new HashSet<>();
	
	@JsonProperty("station")
	protected StationDto station;
	
	@JsonProperty("type")
	protected String type;
	
	@JsonProperty("lst_days")
	protected List<String> lstDays;
	
	@JsonProperty("lst_stripe")
	protected List<String> lstStripe;
	
	@JsonProperty("frequency")
	protected FrequencyDTO frequency;

}
