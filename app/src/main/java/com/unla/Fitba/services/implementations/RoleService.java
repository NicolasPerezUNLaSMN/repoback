package com.unla.Fitba.services.implementations;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.entities.Role;
import com.unla.Fitba.repositories.RoleRepository;

import com.unla.Fitba.services.IRoleService;

@Service("roleService")
public class RoleService implements IRoleService {

	protected static final Logger logger = LogManager.getLogger(RoleService.class);

	@Autowired
	private RoleRepository roleRepository;

	@Override
	public Role checkAndInsertRole(String rolName) {

		Optional<Role> role = roleRepository.findByRolName(rolName);

		if (role.isEmpty()) {
			Role newRole = new Role();
			newRole.setRolName(rolName);
			newRole.setEnable(true);

			return roleRepository.save(newRole);
		}

		return role.get();
	}

}
