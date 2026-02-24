package com.unla.Fitba.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor 
@Setter
@Getter
public class WindAlertNewDto extends AlertNewDto {
	
	@JsonProperty("lst_days")
	private List<String> lstDays;
	
	@JsonProperty("lst_stripe")
	private List<String> lstStripe;

	@JsonProperty("min_intensity")
	private double minIntensity;

	@JsonProperty("max_intensity")
	private double maxIntensity;

	@JsonProperty("lst_direction")
	private List<String> lstDirection;

	@JsonProperty("amount")
	private int amount;
	
	@JsonProperty("frequency")
	private FrequencyDTO frequency;
	
}
