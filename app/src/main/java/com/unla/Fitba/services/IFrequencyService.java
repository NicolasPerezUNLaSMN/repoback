package com.unla.Fitba.services;

import java.util.List;

import com.unla.Fitba.dtos.FrequencyDTO;
import com.unla.Fitba.dtos.FrequencyNewDTO;

public interface IFrequencyService {
	public boolean insert(FrequencyNewDTO frequency) throws Exception;

	public boolean update(FrequencyDTO frequency) throws Exception;

	public List<FrequencyDTO> findAll();
}
