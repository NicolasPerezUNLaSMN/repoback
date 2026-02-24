package com.unla.Fitba.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unla.Fitba.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {

	Optional<Role> findByRolName(String rolName);

}
