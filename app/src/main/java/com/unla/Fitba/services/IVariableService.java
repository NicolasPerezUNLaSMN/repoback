package com.unla.Fitba.services;

import java.util.Optional;

import com.unla.Fitba.dtos.VariableDto;
import com.unla.Fitba.entities.Variable;

public interface IVariableService {

	public Optional<Variable> findById(int id) throws Exception;

	public VariableDto getRain() throws Exception;

	public VariableDto getWindSpeed() throws Exception;

}
