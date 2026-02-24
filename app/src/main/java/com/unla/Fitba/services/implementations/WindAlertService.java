package com.unla.Fitba.services.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.entities.WindAlert;
import com.unla.Fitba.repositories.IWindAlertRepository;
import com.unla.Fitba.services.IWindAlertService;

@Service("WindAlertService")
public class WindAlertService implements IWindAlertService{

	@Autowired
	private IWindAlertRepository windAlertRepository;
	
	@Override
	public WindAlert findById(int id) {
		return windAlertRepository.findById(id);
	}

}
