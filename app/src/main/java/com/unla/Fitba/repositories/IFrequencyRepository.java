package com.unla.Fitba.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unla.Fitba.entities.Frequency;

public interface IFrequencyRepository extends JpaRepository<Frequency, Integer> {
	Frequency findById(int id);
}
