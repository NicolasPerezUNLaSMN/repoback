package com.unla.Fitba.dtos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class UserNewDTO {

	private String name;

	private String lastname;

	private String email;

	private String username;

	private String password;

	private int idRole;

	private LocalDate expirationDate;

}
