package com.unla.Fitba.repositories;

import java.io.Serializable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unla.Fitba.entities.RainAlert;

@Repository
public interface IRainAlertRepository extends JpaRepository<RainAlert, Serializable> {

	public RainAlert findById(int id);
}
