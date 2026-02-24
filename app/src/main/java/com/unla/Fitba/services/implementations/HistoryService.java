package com.unla.Fitba.services.implementations;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.dtos.HistoryDTO;
import com.unla.Fitba.entities.HistoryHumidity;
import com.unla.Fitba.entities.HistoryPrecipitation;
import com.unla.Fitba.entities.HistoryPressure;
import com.unla.Fitba.entities.HistoryTemperature;
import com.unla.Fitba.entities.HistoryWind;
import com.unla.Fitba.repositories.IHistoryHumidityRepository;
import com.unla.Fitba.repositories.IHistoryPrecipitationRepository;
import com.unla.Fitba.repositories.IHistoryPressureRepository;
import com.unla.Fitba.repositories.IHistoryTemperatureRepository;
import com.unla.Fitba.repositories.IHistoryWindRepository;
import com.unla.Fitba.services.IHistoryService;

@Service("historyService")
public class HistoryService implements IHistoryService{

	@Autowired
	private IHistoryWindRepository historyWindRepository;
	@Autowired
	private IHistoryHumidityRepository historyHumidityRepository;
	@Autowired
	private IHistoryPrecipitationRepository historyPrecipitationRepository;
	@Autowired
	private IHistoryTemperatureRepository historyTemperatureRepository;
	@Autowired
	private IHistoryPressureRepository historyPressureRepository;
	
	@Override
	public HistoryDTO findHistoryByIdStationAndYear(int idStation, int year) {
		HistoryDTO historyDTO = new HistoryDTO();
		
		HistoryWind historyWind = historyWindRepository.findByIdStationAndYear(idStation, year);
		HistoryHumidity historyHumidity = historyHumidityRepository.findByIdStationAndYear(idStation, year);
		HistoryPrecipitation historyPrecipitation = historyPrecipitationRepository.findByIdStationAndYear(idStation, year);
		HistoryTemperature historyTemperature = historyTemperatureRepository.findByIdStationAndYear(idStation, year);
		HistoryPressure historyPressure = historyPressureRepository.findByIdStationAndYear(idStation, year);
		
		historyDTO.setPressure(this.passageHistoryPressureToHistoryDTO(historyPressure)); 
		historyDTO.setTemperature(this.passageHistoryTemperatureToHistoryDTO(historyTemperature));
		historyDTO.setPrecipitation(this.passageHistoryPrecipitationToHistoryDTO(historyPrecipitation));
		historyDTO.setHumidity(this.passageHistoryHumidityToHistoryDTO(historyHumidity));
		historyDTO.setWindSpeed(this.passageHistoryWindSpeedToHistoryDTO(historyWind));
		historyDTO.setWindDirection(this.passageHistoryWindDirectionToHistoryDTO(historyWind));
		
		return historyDTO;
	}
	
	public double passageDirectionToDegree(String direction) {
		Double degree = 0.0;
			
			if(direction.equalsIgnoreCase("N")) {
				degree = 0.0;
			}
			if(direction.equalsIgnoreCase("NNE")) {
				degree = 22.5;
			}
			if(direction.equalsIgnoreCase("NE")) {
				degree = 45.0;
			}
			if(direction.equalsIgnoreCase("ENE")) {
				degree = 45.0;
			}
			if(direction.equalsIgnoreCase("E")) {
				degree = 90.0;
			}
			if(direction.equalsIgnoreCase("ESE")) {
				degree = 112.5;
			}
			if(direction.equalsIgnoreCase("SE")) {
				degree = 135.0;
			}
			if(direction.equalsIgnoreCase("SSE")) {
				degree = 157.5;
			}
			if(direction.equalsIgnoreCase("S")) {
				degree = 180.0;
			}
			if(direction.equalsIgnoreCase("SSW")) {
				degree = 202.5;
			}
			if(direction.equalsIgnoreCase("SO") || direction.equalsIgnoreCase("SW")) {
				degree = 225.0;
			}
			if(direction.equalsIgnoreCase("WSW")) {
				degree = 247.5;
			}
			if(direction.equalsIgnoreCase("W")) {
				degree = 270.0;
			}
			if(direction.equalsIgnoreCase("WNW")) {
				degree = 292.5;
			}
			if(direction.equalsIgnoreCase("NO") || direction.equalsIgnoreCase("NW")) {
				degree = 315.0;
			}
			if(direction.equalsIgnoreCase("NNW")) {
				degree = 337.5;
			}
		
		return degree;
	}
	public List<Double> passageHistoryPressureToHistoryDTO (HistoryPressure historyPressure){
		List<Double> lst = new ArrayList<Double>();

			lst.add(historyPressure.getJanuaryPressure());
			lst.add(historyPressure.getFebruaryPressure());
			lst.add(historyPressure.getMarchPressure());
			lst.add(historyPressure.getAprilPressure());
			lst.add(historyPressure.getMayPressure());
			lst.add(historyPressure.getJunePressure());
			lst.add(historyPressure.getJulyPressure());
			lst.add(historyPressure.getAugustPressure());
			lst.add(historyPressure.getSeptemberPressure());
			lst.add(historyPressure.getOctoberPressure());
			lst.add(historyPressure.getNovemberPressure());
			lst.add(historyPressure.getDecemberPressure());

		return lst;
	}

	public List<Double> passageHistoryTemperatureToHistoryDTO (HistoryTemperature historyTemperature){
		List<Double> lst = new ArrayList<Double>();

			lst.add(historyTemperature.getJanuaryTemperatureMed());
			lst.add(historyTemperature.getFebruaryTemperatureMed());
			lst.add(historyTemperature.getMarchTemperatureMed());
			lst.add(historyTemperature.getAprilTemperatureMed());
			lst.add(historyTemperature.getMayTemperatureMed());
			lst.add(historyTemperature.getJuneTemperatureMed());
			lst.add(historyTemperature.getJulyTemperatureMed());
			lst.add(historyTemperature.getAugustTemperatureMed());
			lst.add(historyTemperature.getSeptemberTemperatureMed());
			lst.add(historyTemperature.getOctoberTemperatureMed());
			lst.add(historyTemperature.getNovemberTemperatureMed());
			lst.add(historyTemperature.getDecemberTemperatureMed());

		return lst;
	}

	public List<Double> passageHistoryPrecipitationToHistoryDTO (HistoryPrecipitation historyPrecipitation){
		List<Double> lst = new ArrayList<Double>();

			lst.add(historyPrecipitation.getJanuaryPrecipitation());
			lst.add(historyPrecipitation.getFebruaryPecipitation());
			lst.add(historyPrecipitation.getMarchPrecipitation());
			lst.add(historyPrecipitation.getAprilPrecipitation());
			lst.add(historyPrecipitation.getMayPrecipitation());
			lst.add(historyPrecipitation.getJunePrecipitation());
			lst.add(historyPrecipitation.getJulyPrecipitation());
			lst.add(historyPrecipitation.getAugustPrecipitation());
			lst.add(historyPrecipitation.getSeptemberPrecipitation());
			lst.add(historyPrecipitation.getOctoberPrecipitation());
			lst.add(historyPrecipitation.getNovemberPrecipitation());
			lst.add(historyPrecipitation.getDecemberPrecipitation());

		return lst;
	}

	public List<Double> passageHistoryHumidityToHistoryDTO (HistoryHumidity historyHumidity){
		List<Double> lst = new ArrayList<Double>();

			lst.add(historyHumidity.getJanuaryHumidity());
			lst.add(historyHumidity.getFebruaryHumidity());
			lst.add(historyHumidity.getMarchHumidity());
			lst.add(historyHumidity.getAprilHumidity());
			lst.add(historyHumidity.getMayHumidity());
			lst.add(historyHumidity.getJuneHumidity());
			lst.add(historyHumidity.getJulyHumidity());
			lst.add(historyHumidity.getAugustHumidity());
			lst.add(historyHumidity.getSeptemberHumidity());
			lst.add(historyHumidity.getOctoberHumidity());
			lst.add(historyHumidity.getNovemberHumidity());
			lst.add(historyHumidity.getDecemberHumidity());

		return lst;
	}

	public List<Double> passageHistoryWindSpeedToHistoryDTO (HistoryWind historyWind){
		List<Double> lst = new ArrayList<Double>();

			lst.add(historyWind.getJanuaryWindSpeed());
			lst.add(historyWind.getFebruaryWindSpeed());
			lst.add(historyWind.getMarchWindSpeed());
			lst.add(historyWind.getAprilWindSpeed());
			lst.add(historyWind.getMayWindSpeed());
			lst.add(historyWind.getJuneWindSpeed());
			lst.add(historyWind.getJulyWindSpeed());
			lst.add(historyWind.getAugustWindSpeed());
			lst.add(historyWind.getSeptemberWindSpeed());
			lst.add(historyWind.getOctoberWindSpeed());
			lst.add(historyWind.getNovemberWindSpeed());
			lst.add(historyWind.getDecemberWindSpeed());

		return lst;
	}

	public List<Double> passageHistoryWindDirectionToHistoryDTO (HistoryWind historyWind){
		List<Double> lst = new ArrayList<Double>();

		if(!historyWind.getJanuaryWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getJanuaryWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getFebruaryWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getFebruaryWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getMarchWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getMarchWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getAprilWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getAprilWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getMayWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getMayWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getJuneWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getJuneWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getJulyWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getJulyWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getAugustWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getAugustWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getSeptemberWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getSeptemberWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getOctoberWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getOctoberWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getNovemberWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getNovemberWindDirection()));
		}else {
			lst.add(null);
		}
		if(!historyWind.getDecemberWindDirection().isEmpty()) {
			lst.add(this.passageDirectionToDegree(historyWind.getDecemberWindDirection()));
		}else {
			lst.add(null);
		}

		return lst;
	}
}
