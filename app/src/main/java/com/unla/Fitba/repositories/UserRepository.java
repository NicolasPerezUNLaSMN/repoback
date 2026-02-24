package com.unla.Fitba.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.unla.Fitba.entities.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	User findById(int id);

	@Query(value = "select * from users u where u.username=:username", nativeQuery = true)
	Optional<User> findByUsername(@Param("username") String username);

	@Query(value = "select * from users u where u.username=:username and u.enable = true", nativeQuery = true)
	Optional<User> findByUsernameEnable(@Param("username") String username);

	@Query(value = "SELECT * FROM users u WHERE u.enable = true AND u.email IS NOT NULL", nativeQuery = true)
	List<User> findActiveUsersWithEmail();
}
