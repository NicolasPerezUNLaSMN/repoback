package com.unla.Fitba.services;

import java.util.List;
import java.util.Set;

import com.unla.Fitba.dtos.AlertDto;
import com.unla.Fitba.dtos.RainAlertDto;
import com.unla.Fitba.dtos.RainAlertNewDto;
import com.unla.Fitba.dtos.RainAlertVariableDto;
import com.unla.Fitba.dtos.WindAlertDto;
import com.unla.Fitba.dtos.WindAlertNewDto;
import com.unla.Fitba.dtos.WindAlertVariableDto;
import com.unla.Fitba.entities.Frequency;
import com.unla.Fitba.entities.Station;
import com.unla.Fitba.entities.User;

public interface IAlertService {
	
	public boolean insertRainAlert(RainAlertNewDto alert) throws Exception;
	
	public boolean insertWindAlert(WindAlertNewDto alertDto) throws Exception;
	
	public RainAlertVariableDto findById(int idAlert) throws Exception;
	
	public WindAlertVariableDto windFindById(int id)throws Exception;

	public List<AlertDto> findByUser(int idUser);
	
	public boolean updateWindAlert(WindAlertDto alertDto, int id) throws Exception;
	
	public boolean updateRainAlert(RainAlertDto alertDto, int id) throws Exception;
	
	public AlertDto passageAlertToAlertDto(int id,User user,Station station,Set<User> lstUser, String type,  String lstDay, String lstStripe, Frequency frequency);
	
	public boolean deleteAlert(int id) throws Exception;
	
	public void procesoControlAlertas();
}
