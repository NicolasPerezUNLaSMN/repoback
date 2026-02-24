package com.unla.Fitba.services.implementations;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.unla.Fitba.dtos.RoleDTO;
import com.unla.Fitba.dtos.UserDTO;
import com.unla.Fitba.entities.Role;
import com.unla.Fitba.entities.User;
import com.unla.Fitba.repositories.UserRepository;
import com.unla.Fitba.security.dtos.JwtDTO;

import com.unla.Fitba.services.IUserService;

@Service("userService")
public class UserService implements IUserService {

	@Autowired
	private UserRepository userRepositorio;

	@Autowired
	PasswordEncoder passwordEncoder;

	protected static final Logger logger = LogManager.getLogger(UserService.class);

	@Override
	public JwtDTO checkAndInsertUser(int idUser, String username, Role role) {

		Optional<User> user = userRepositorio.findByUsername(username);

		if (user.isPresent()) {
			return passageUserToJwtDto(user.get());
		}

		User userToInsert = new User();
		userToInsert.setUsername(username);
		userToInsert.setRole(role);
		userToInsert.setEnable(true);

		return passageUserToJwtDto(userRepositorio.save(userToInsert));
	}

	public JwtDTO passageUserToJwtDto(User user) {
		JwtDTO jwtDto = new JwtDTO();
		jwtDto.setId(user.getId());
		jwtDto.setUsername(user.getUsername());
		jwtDto.setEmail(user.getEmail());
		jwtDto.setRole(new RoleDTO(user.getRole().getId(), user.getRole().getRolName()));
		return jwtDto;
	}

	@Override
	public Optional<User> findByUsername(String username) {
		return userRepositorio.findByUsername(username);
	}

	@Override
	public JwtDTO userIdentification(String token, String username) throws Exception {
		Optional<User> user = userRepositorio.findByUsernameEnable(username);
		JwtDTO jwtDTO = new JwtDTO();
		if (!user.isPresent())
			throw new Exception("El usuario ingresado es incorrecto");
		jwtDTO.setId(user.get().getId());
		jwtDTO.setUsername(user.get().getUsername());
		jwtDTO.setEmail(user.get().getEmail());
		RoleDTO r = new RoleDTO(user.get().getRole().getId(), user.get().getRole().getRolName());
		jwtDTO.setRole(r);
		jwtDTO.setToken(token);
		logger.info("Metodo: userIdentification - El usuario inicio sesion correctamente - Usuario: " + username);
		return jwtDTO;
	}

	public UserDTO passageUserToUserDto(User user) {
		UserDTO dto = new UserDTO();
		dto.setId(user.getId());
		dto.setUsername(user.getUsername());
		dto.setEmail(user.getEmail());
		RoleDTO r = new RoleDTO(user.getRole().getId(), user.getRole().getRolName());
		dto.setRole(r);
		return dto;
	}

	@Override
	public boolean updateEmail(int id, String email) throws Exception {
		User user = userRepositorio.findById(id);

		if (user == null) {
			throw new Exception("El usuario no existe");
		}

		user.setEmail(email);

		return userRepositorio.save(user) != null;
	}

	@Override
	public List<UserDTO> findAll() {
		return userRepositorio.findActiveUsersWithEmail().stream().map(this::passageUserToUserDto).collect(Collectors.toList());
	}

}
