package com.unla.Fitba.dtos.email;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
public class SendMailDTO {

	private String email;
	
	private String content;
	
	private String subject;
}
