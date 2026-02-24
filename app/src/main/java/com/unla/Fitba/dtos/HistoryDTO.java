package com.unla.Fitba.dtos;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@ToString
public class HistoryDTO {
	
	private List<Double> temperature = new ArrayList<Double>();
	private List<Double> precipitation = new ArrayList<Double>();
	private List<Double> pressure = new ArrayList<Double>();
	private List<Double> humidity = new ArrayList<Double>();
	private List<Double> windSpeed = new ArrayList<Double>();
	private List<Double> windDirection = new ArrayList<Double>();
}
