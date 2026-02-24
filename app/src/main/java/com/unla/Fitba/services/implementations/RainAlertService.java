package com.unla.Fitba.services.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.entities.RainAlert;
import com.unla.Fitba.repositories.IRainAlertRepository;
import com.unla.Fitba.services.IRainAlertService;

@Service("RainAlertService")
public class RainAlertService implements IRainAlertService{

	@Autowired 
	private IRainAlertRepository rainAlertRepository;
	
	@Override
	public RainAlert findById(int id) {
		return rainAlertRepository.findById(id);
	}

}
