package com.unla.Fitba.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor 
@Setter
@Getter
public class MeteogramTimeseriesDTO {
	private String time;
	private MeteogramDataDTO data;
}
