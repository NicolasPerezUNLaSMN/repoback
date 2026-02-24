package com.unla.Fitba.dtos;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor 
@Setter
@Getter
public class RainAlertNewDto  extends AlertNewDto{
	
	@JsonProperty("millimeters")
	private double millimeters;
	
	@JsonProperty("intervalMinutes")
	private int intervalMinutes;
	
	public RainAlertNewDto(UserDTO user, Set<UserDTO> users, StationDto station, String type,double millimeters, int intervalMinutes, List<String> lstDays, List<String> lstStripe,FrequencyDTO frequency) {
		super(user, users, station, type, lstDays, lstStripe, frequency);
		this.millimeters = millimeters;
		this.intervalMinutes = intervalMinutes;
	}
}
