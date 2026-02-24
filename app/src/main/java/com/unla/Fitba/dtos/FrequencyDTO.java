package com.unla.Fitba.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@ToString
public class FrequencyDTO {
	private int id;
	private String name;
	private int frequency;
}
