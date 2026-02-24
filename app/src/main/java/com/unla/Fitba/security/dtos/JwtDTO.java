package com.unla.Fitba.security.dtos;

import com.unla.Fitba.dtos.RoleDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class JwtDTO {

	private int id;

	private String email;

	private String username;

	private RoleDTO role;

	private String token;

}
