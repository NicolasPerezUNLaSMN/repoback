package com.unla.Fitba.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
public class VariableDto {

	@JsonProperty("name")
	private String name;
	
	@JsonProperty("unit")
	private String unit;
	
	@JsonProperty("rank_since")
	private double rankSince;
	
	@JsonProperty("rank_until")
	private double rankUntil;
	
	@JsonProperty("space")
	private double space;
	
	@JsonProperty("var_default")
	private double varDefault;
	
	@JsonProperty("lst_frequency")
	private List<FrequencyDTO> lst_frequency;
	
	
}
