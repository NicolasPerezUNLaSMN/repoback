package com.unla.Fitba.dtos;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@ToString
public class StationsDataListDto {
	
	@JsonProperty("id")
	private int station_id;
	@JsonProperty("registros")
	private List<StationDataDto> lstStationData= new ArrayList<StationDataDto>();
}
