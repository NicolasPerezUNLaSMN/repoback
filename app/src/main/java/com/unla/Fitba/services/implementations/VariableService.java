package com.unla.Fitba.services.implementations;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.dtos.FrequencyDTO;
import com.unla.Fitba.dtos.VariableDto;
import com.unla.Fitba.entities.Frequency;
import com.unla.Fitba.entities.Variable;
import com.unla.Fitba.repositories.IFrequencyRepository;
import com.unla.Fitba.repositories.IVariableRepository;
import com.unla.Fitba.services.IVariableService;

@Service("variableService")
public class VariableService implements IVariableService{

	@Autowired
	private IVariableRepository variableRepositorio;
	
	@Autowired
	private IFrequencyRepository frequencyRepositorio;
	
	@Autowired
	private FrequencyService frequencyService;
	
	@Override
	public Optional<Variable> findById(int id) throws Exception {
		return variableRepositorio.findById(id);
	}

	@Override
	public VariableDto getRain()throws Exception {
		Optional<Variable> variable = findById(1);
		List<Frequency> lstFrequency = frequencyRepositorio.findAll();
		if(!variable.isPresent()) throw new Exception("Variable no encontrada");
		VariableDto dto = new VariableDto(variable.get().getName(), variable.get().getUnit(), variable.get().getRankSince(),
				variable.get().getRankUntil(), variable.get().getSpace(), variable.get().getVarDefault(),
				this.passageFrequencyToFrequencyDTO(lstFrequency));
		return dto;
	}

	@Override
	public VariableDto getWindSpeed() throws Exception {
		Optional<Variable> variable = findById(2);
		List<Frequency> lstFrequency = frequencyRepositorio.findAll();
		if(!variable.isPresent()) throw new Exception("Variable no encontrada");
		VariableDto dto = new VariableDto(variable.get().getName(), variable.get().getUnit(), variable.get().getRankSince(),
				variable.get().getRankUntil(), variable.get().getSpace(), variable.get().getVarDefault(),this.passageFrequencyToFrequencyDTO(lstFrequency));
		return dto;
	}
	
	public List<FrequencyDTO> passageFrequencyToFrequencyDTO(List<Frequency> lst) {
		List<FrequencyDTO> lstDTO = lst.stream().map(frequencyAux-> frequencyService.passageFrequencyToFrequencyDto(frequencyAux)).collect(Collectors.toList());
		return lstDTO;
	}
	
}
