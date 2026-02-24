package com.unla.Fitba.services;

import java.util.List;
import java.util.Optional;

import com.unla.Fitba.dtos.UserDTO;
import com.unla.Fitba.entities.Role;
import com.unla.Fitba.entities.User;
import com.unla.Fitba.security.dtos.JwtDTO;

public interface IUserService {

	public JwtDTO checkAndInsertUser(int idUser, String username, Role role);

	public Optional<User> findByUsername(String username);

	public JwtDTO userIdentification(String token, String username) throws Exception;

	public boolean updateEmail(int id, String email) throws Exception;

	public List<UserDTO> findAll();
}
