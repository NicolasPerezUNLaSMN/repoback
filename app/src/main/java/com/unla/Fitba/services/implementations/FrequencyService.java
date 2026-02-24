package com.unla.Fitba.services.implementations;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.dtos.FrequencyDTO;
import com.unla.Fitba.dtos.FrequencyNewDTO;
import com.unla.Fitba.entities.Frequency;
import com.unla.Fitba.repositories.IFrequencyRepository;
import com.unla.Fitba.services.IFrequencyService;

@Service("frequencyService")
public class FrequencyService implements IFrequencyService{

	@Autowired
	private IFrequencyRepository frequencyRepositorio;
	
	@Override
	public boolean insert(FrequencyNewDTO newFrequency) throws Exception {
		String	info = validationsFrequencyNew(newFrequency);
		if(!info.isEmpty())throw new Exception(info);
		Frequency frequency = passageFrequencyNewDtoTOFrequency(newFrequency);	
		frequencyRepositorio.save(frequency);
		return true;
	}
	
	@Override
	public List<FrequencyDTO> findAll() {
		List<Frequency> frequency = frequencyRepositorio.findAll();
		if(frequency != null) {
		return frequency.stream().map(user -> passageFrequencyToFrequencyDto(user)).collect(Collectors.toList());
		}
		return null;
	}
	
	@Override
	public boolean update(FrequencyDTO dto) throws Exception {
		Frequency frequency = frequencyRepositorio.findById(dto.getId());
		String	info = validacionesFrequencyUpdate(dto, frequency);
		if(!info.isEmpty())throw new Exception(info);
		frequencyRepositorio.save(passageFrequencyDtoToFrequencyUpdate(dto,frequency));
		return true;
	}
	
	public Frequency passageFrequencyNewDtoTOFrequency(FrequencyNewDTO dto) {
		Frequency frequency = new Frequency();	
		frequency.setName(dto.getName());
		frequency.setFrequency(dto.getFrequency());
		return frequency;
	}
	
	public String validationsFrequencyNew(FrequencyNewDTO dto) {
		String	info = "";
		if(dto.getName().isBlank()) {
			info = "El nombre no puede estar vacio";
		}
		return info;
	}

	public FrequencyDTO passageFrequencyToFrequencyDto(Frequency frequency) {
		FrequencyDTO dto = new FrequencyDTO();
		dto.setId(frequency.getId());
		dto.setName(frequency.getName());
		dto.setFrequency(frequency.getFrequency());
		return dto;
	}
	
	public Frequency passageFrequencyDtoToFrequencyUpdate(FrequencyDTO dto, Frequency frequency) {
		frequency.setName(dto.getName());
		frequency.setFrequency(dto.getFrequency());
		return frequency;
	}

	public String validacionesFrequencyUpdate(FrequencyDTO dto, Frequency user) {
		String	info = "";
		if(user == null) {
			info = "El usuario no se encuentra registrado";
		}
		if(dto.getName().isBlank()) {
			info ="El nombre no puede estar vacio";
		}
		return info;
	}
	

}
