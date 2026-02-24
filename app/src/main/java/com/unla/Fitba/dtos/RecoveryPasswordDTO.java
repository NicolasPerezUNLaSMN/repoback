package com.unla.Fitba.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
public class RecoveryPasswordDTO {

	private String password;
	
	private String token;
	
}
