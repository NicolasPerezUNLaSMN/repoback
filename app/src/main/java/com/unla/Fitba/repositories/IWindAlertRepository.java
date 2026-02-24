package com.unla.Fitba.repositories;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unla.Fitba.entities.WindAlert;

@Repository
public interface IWindAlertRepository extends JpaRepository<WindAlert, Serializable> {
	public WindAlert findById(int id);
}
