package com.unla.Fitba.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor 
@Setter
@Getter
public class MeteogramDataDTO {
	private MeteogramInstantDTO instant;
	private MeteogramNextDTO next_1_hours;
}
