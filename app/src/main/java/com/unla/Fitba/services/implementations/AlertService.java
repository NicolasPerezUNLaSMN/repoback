package com.unla.Fitba.services.implementations;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unla.Fitba.dtos.AlertDto;
import com.unla.Fitba.dtos.FrequencyDTO;
import com.unla.Fitba.dtos.RainAlertDto;
import com.unla.Fitba.dtos.RainAlertNewDto;
import com.unla.Fitba.dtos.RainAlertVariableDto;
import com.unla.Fitba.dtos.StationDto;
import com.unla.Fitba.dtos.UserDTO;
import com.unla.Fitba.dtos.VariableDto;
import com.unla.Fitba.dtos.WindAlertDto;
import com.unla.Fitba.dtos.WindAlertNewDto;
import com.unla.Fitba.dtos.WindAlertVariableDto;
import com.unla.Fitba.entities.Frequency;
import com.unla.Fitba.entities.RainAlert;
import com.unla.Fitba.entities.Station;
import com.unla.Fitba.entities.User;
import com.unla.Fitba.entities.WindAlert;
import com.unla.Fitba.repositories.IAlertRepository;
import com.unla.Fitba.repositories.IFrequencyRepository;
import com.unla.Fitba.repositories.IStationRepository;
import com.unla.Fitba.repositories.UserRepository;
import com.unla.Fitba.services.IAlertService;

import java.util.stream.Collectors;

@Service("alertsService")
public class AlertService implements IAlertService{

	protected static final Logger logger = LogManager.getLogger(AlertService.class);

	@Autowired
	private IAlertRepository iAlertRepository;

	@Autowired
	private UserService userService;

	@Autowired
	private StationService stationService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private IStationRepository stationRepository;

	@Autowired
	private IFrequencyRepository frequencyRepository;

	@Autowired
	private VariableService variableService;

	@Autowired
	private FrequencyService frequencyService;

	public WindAlertDto passageWindAlertToWindAlertDto(int id,User user,Station station,Set<User> lstUser,int amount,
			double maxIntensity,double minIntensity,String lstDirection,
			String lstStripe,String lstDay, Frequency frequency) {

		UserDTO userDto = userService.passageUserToUserDto(user);
		Set<UserDTO> lstUserDto = new HashSet<>();

		for(User u : lstUser) {
			UserDTO aux = userService.passageUserToUserDto(u);
			lstUserDto.add(aux);
		}

		StationDto stationDto = stationService.passageStationToStationDto(station.getName(),station.getReference(), 
				station.getAddress(),station.getLongitude(),station.getLatitude(), station.getAltitude());

		WindAlertDto dto = new WindAlertDto(id, userDto,lstUserDto,stationDto, "VIENTO",minIntensity,maxIntensity,amount, passageStringToListString(lstDay), passageStringToListString(lstStripe),frequencyService.passageFrequencyToFrequencyDto(frequency));
		dto.setLstDirection(this.passageStringToListString(lstDirection));
		return dto;
	}

	public WindAlert passageWindAlertDtoToWindAlert(int id,User user,Station station,Set<User> lstUser,
			List<String> lstDay, List<String> lstStripe, 
			double minIntensity, double maxIntensity, 
			List<String> lstDirection, int amount, Frequency frequency) {

		WindAlert windAlert = new WindAlert(id, user,lstUser,station,minIntensity,maxIntensity,amount, this.passageListStringToString(lstDay), this.passageListStringToString(lstStripe),frequency);
		windAlert.setLstDirection(this.passageListStringToString(lstDirection));
		return windAlert;
	}

	public WindAlert passageWindAlertNewDtoToWindAlert(User user,Station station,Set<User> lstUser,
			List<String> lstDay, List<String> lstStripe, 
			double minIntensity, double maxIntensity, 
			List<String> lstDirection, int amount) {

		WindAlert windAlert = new WindAlert(user,lstUser,station,minIntensity,maxIntensity,amount, this.passageListStringToString(lstDay), this.passageListStringToString(lstStripe),null);
		windAlert.setLstDirection(this.passageListStringToString(lstDirection));
		return windAlert;
	}

	public List<String> passageStringToListString(String string){
		List<String> lst = new ArrayList<String>();
		String aux = "";
		for(int i=0;i<string.length();i++) {
			if(!(string.charAt(i)==';')) {
				aux = aux+String.valueOf(string.charAt(i));
			}else {
				lst.add(aux);
				aux="";
			}
		}
		return lst;
	}

	public String passageListStringToString(List<String> lst) {
		String string="";
		for(String s :lst) {
			string= string + s +";";
		}	
		return string;
	}

	public RainAlert passageRainAlertDtoToRainAlert(int id,User user,Station station,Set<User> lstUser,double milimiters, int intervalMinutes, List<String> lstDay, List<String> lstStripe, Frequency frequency) {
		RainAlert rainAlert = new RainAlert(id, user,lstUser,station,milimiters,intervalMinutes, this.passageListStringToString(lstDay), this.passageListStringToString(lstStripe),frequency);
		return rainAlert;
	}

	public RainAlert passageRainAlertNewDtoToRainAlert(User user,Station station,Set<User> lstUser,double milimiters, int intervalMinutes, List<String> lstDay, List<String> lstStripe) {
		return new RainAlert(user,lstUser,station,milimiters,intervalMinutes, this.passageListStringToString(lstDay), this.passageListStringToString(lstStripe),null);
	}

	public RainAlertDto passageRainAlertToRainAlertDto(int id,User user,Station station,Set<User> lstUser,double milimiters, int intervalMinutes,  String lstDays,String lstStripe,Frequency frequency) {

		UserDTO userDto = userService.passageUserToUserDto(user);

		Set<UserDTO> lstUserDto = new HashSet<>();

		for(User u : lstUser) {
			UserDTO aux = userService.passageUserToUserDto(u);
			lstUserDto.add(aux);
		}

		StationDto stationDto = stationService.passageStationToStationDto(station.getName(),station.getReference(), 
				station.getAddress(),station.getLongitude(),station.getLatitude(), station.getAltitude());



		RainAlertDto alert = new RainAlertDto(id, userDto,lstUserDto,stationDto, "LLUVIA", milimiters,intervalMinutes, this.passageStringToListString(lstDays), this.passageStringToListString(lstStripe),frequencyService.passageFrequencyToFrequencyDto(frequency));
		return alert;
	}

	public AlertDto passageAlertToAlertDto(int id,User user,Station station,Set<User> lstUser, String type, String lstDay, String lstStripe,Frequency frequency) {

		UserDTO userDto = userService.passageUserToUserDto(user);
		Set<UserDTO> lstUserDto = new HashSet<>();

		for(User u : lstUser) {
			UserDTO aux = userService.passageUserToUserDto(u);
			lstUserDto.add(aux);
		}

		StationDto stationDto = stationService.passageStationToStationDto(station.getName(),station.getReference(), 
				station.getAddress(),station.getLongitude(),station.getLatitude(), station.getAltitude());

		AlertDto dto = new AlertDto(id, userDto,lstUserDto,stationDto, type, passageStringToListString(lstDay),passageStringToListString(lstStripe),frequencyService.passageFrequencyToFrequencyDto(frequency));

		return dto;
	}

	@Override
	public boolean insertRainAlert(RainAlertNewDto alertDto) throws Exception{

		User user = userRepository.findById(alertDto.getUser().getId());

		Station station = stationRepository.findByName(alertDto.getStation().getName());

		RainAlert alertAux = iAlertRepository.findAlertsByData(station.getId(), user.getId(), alertDto.getIntervalMinutes(), alertDto.getMillimeters());

		Frequency frequency = frequencyRepository.findById(alertDto.getFrequency().getId());

		if (alertAux!=null)  throw new Exception ("La alerta lluvia ya existe");

		if(!(validationsDays(alertDto.getLstDays()) && validationsStripe(alertDto.getLstStripe()))) throw new Exception("Error en las listas");

		Set<User> lstUser = new HashSet<>();

		for(UserDTO u : alertDto.getUsers()) {
			User aux = userRepository.findById(u.getId());
			lstUser.add(aux);
		}


		RainAlert alert = this.passageRainAlertNewDtoToRainAlert(user,station, lstUser, alertDto.getMillimeters(), alertDto.getIntervalMinutes(), alertDto.getLstDays(), alertDto.getLstStripe());

		alert.setEnabled(true);
		alert.setFrequency(frequency);

		try {
			iAlertRepository.save(alert);
			return true;
		}catch (Exception he){
			logger.error("Metodo: insertRainAlert - Ocurrio un error al insertar la alerta de lluvia en la base de datos: " +he.getMessage());
			return false;
		}
	}

	@Override
	public boolean insertWindAlert(WindAlertNewDto alertDto) throws Exception {

		User user = userRepository.findById(alertDto.getUser().getId());

		Station station = stationRepository.findByName(alertDto.getStation().getName());

		WindAlert alertR = iAlertRepository.findAlertsByData(station.getId(), user.getId(), alertDto.getMaxIntensity(), alertDto.getMinIntensity());

		Frequency frequency = frequencyRepository.findById(alertDto.getFrequency().getId());

		if (alertR!=null)  throw new Exception ("La alerta viento ya existe");

		if(!(validationsDays(alertDto.getLstDays()) && validationsStripe(alertDto.getLstStripe()))) throw new Exception("Error en las listas");

		alertDto.setAmount(0);

		Set<User> lstUser = new HashSet<>();

		for(UserDTO u : alertDto.getUsers()) {
			User aux = userRepository.findById(u.getId());
			lstUser.add(aux);
		}

		WindAlert alert = passageWindAlertNewDtoToWindAlert(user,station, lstUser, alertDto.getLstDays(), alertDto.getLstStripe(), alertDto.getMinIntensity(), alertDto.getMaxIntensity(),alertDto.getLstDirection(),alertDto.getAmount());

		alert.setEnabled(true);
		alert.setFrequency(frequency);

		try {
			iAlertRepository.save(alert);
			return true;
		}catch (Exception he){
			logger.error("Metodo: insertWindAlert - Ocurrio un error al insertar la alerta de viento en la base de datos: " +he.getMessage());
			return false;
		}

	}

	public RainAlertVariableDto findById(int idAlert) throws Exception{
		RainAlert alert = iAlertRepository.rainAlertFindById(idAlert);
		if(alert==null)throw new Exception("Alerta de lluvia no encontrada");

		VariableDto variable = variableService.getRain();

		variable.setVarDefault(alert.getMillimeters());

		UserDTO user = userService.passageUserToUserDto(alert.getUser());

		List<UserDTO> users = alert.getUsers().stream().map(useraux-> userService.passageUserToUserDto(useraux)).collect(Collectors.toList());

		StationDto station = stationService.passageStationToStationDto(alert.getStation().getName(),
				alert.getStation().getReference(),
				alert.getStation().getAddress(),alert.getStation().getLongitude(),
				alert.getStation().getLatitude(),alert.getStation().getAltitude());
		station.setId(alert.getStation().getId());

		FrequencyDTO frequency = frequencyService.passageFrequencyToFrequencyDto(alert.getFrequency());

		return new RainAlertVariableDto(alert.getId(), user,users,station,"LLUVIA",
				alert.getMillimeters(),alert.getIntervalMinutes(),variable, this.passageStringToListString(alert.getLstDays()), this.passageStringToListString(alert.getLstStripe()),frequency);
	}

	@Override
	public WindAlertVariableDto windFindById(int id)throws Exception{
		Optional<WindAlert> windAlert =  iAlertRepository.windFindById(id);
		if(!windAlert.isPresent()) throw new Exception("La alerta viento no se encuentra");

		VariableDto variable = variableService.getWindSpeed();

		variable.setVarDefault(windAlert.get().getMinIntensity());

		StationDto station = stationService.passageStationToStationDto(windAlert.get().getStation().getName(),
				windAlert.get().getStation().getReference(), windAlert.get().getStation().getAddress(),windAlert.get().getStation().getLongitude(),windAlert.get().getStation().
				getLatitude(), windAlert.get().getStation().getAltitude());

		station.setId(windAlert.get().getStation().getId());

		WindAlertVariableDto alertWind = new WindAlertVariableDto(windAlert.get().getId(), passageStringToListString(windAlert.get().getLstDays()), passageStringToListString(windAlert.get().getLstStripe()), 
				userService.passageUserToUserDto(windAlert.get().getUser()), passageStringToListString(windAlert.get().getLstDirection()), 
				windAlert.get().getUsers().stream().map(user -> userService.passageUserToUserDto(user)).collect(Collectors.toList()), windAlert.get().getMinIntensity(), 
				windAlert.get().getMaxIntensity(), station, variable, frequencyService.passageFrequencyToFrequencyDto(windAlert.get().getFrequency()));


		return alertWind;
	}

	public List<AlertDto> findByUser(int idUser) {
		List<RainAlert> rainAlerts = iAlertRepository.findRainAlertsByUser(idUser);
		List<WindAlert> windAlerts = iAlertRepository.findWindAlertsByUser(idUser);
		List<AlertDto> alertsDto = new ArrayList<AlertDto>();

		for (RainAlert ra : rainAlerts) {
			alertsDto.add(passageAlertToAlertDto(ra.getId(), ra.getUser(),ra.getStation(),ra.getUsers(),"LLUVIA", ra.getLstDays(),ra.getLstStripe(),ra.getFrequency()));		
		}
		for (WindAlert wa : windAlerts) {
			alertsDto.add(passageAlertToAlertDto(wa.getId(), wa.getUser(), wa.getStation(), wa.getUsers(), "VIENTO", wa.getLstDays(), wa.getLstDays(),wa.getFrequency()));	
		}

		return alertsDto;
	} 

	@Override
	public boolean updateWindAlert(WindAlertDto alertDto, int id) throws Exception{

		if (alertDto.getId()!=id) throw new Exception ("El id de path es distinto que el del objeto que desea actualizar");

		Optional<WindAlert> windAlert =  iAlertRepository.windFindById(id);
		if(!windAlert.isPresent())throw new Exception("La alerta viento no se encuentra");

		Station station = stationRepository.findByName(alertDto.getStation().getName());
		if(station == null)throw new Exception("La estacion no se encuentra");
		windAlert.get().setStation(station);

		String info = validationsAlertWindDto(alertDto);
		if(!info.isEmpty()) throw new Exception(info);

		Set<User> lstUser = new HashSet<>();

		for(UserDTO u : alertDto.getUsers()) {
			User aux = userRepository.findById(u.getId());
			if(aux == null || aux.isEnable() == false) throw new Exception("No se ha encontrado el usuario con el id: "+ u.getId());
			lstUser.add(aux);
		}

		windAlert.get().setLstDays(passageListStringToString(alertDto.getLstDays())); 
		windAlert.get().setLstDirection(passageListStringToString(alertDto.getLstDirection()));
		windAlert.get().setMinIntensity(alertDto.getMinIntensity());
		windAlert.get().setMaxIntensity(alertDto.getMaxIntensity());
		windAlert.get().setLstStripe(passageListStringToString(alertDto.getLstStripe()));
		windAlert.get().setUsers(lstUser);
		
		Frequency frequency = frequencyRepository.findById(alertDto.getFrequency().getId());
		if(frequency == null) throw new Exception("La frecuencia no se encuentra");
		windAlert.get().setFrequency(frequency);
		
		WindAlert alertR = iAlertRepository.findAlertsByData(station.getId(), alertDto.getUser().getId(), alertDto.getMaxIntensity(), alertDto.getMinIntensity());

		if (alertR!=null && alertR.getId()!=id)  throw new Exception ("Usted ya tiene una alerta con los datos que desea actulizar");
		
		
		iAlertRepository.save(windAlert.get());

		return true;
	}

	@Override
	public boolean updateRainAlert(RainAlertDto alertDto, int id) throws Exception {

		if (alertDto.getId()!=id) throw new Exception ("El id de path es distinto que el del objeto que desea actualizar");

		Optional<RainAlert> rainAlert =  Optional.ofNullable(iAlertRepository.rainAlertFindById(id));
		if(!rainAlert.isPresent())throw new Exception("La alerta viento no se encuentra");

		Station station = stationRepository.findByName(alertDto.getStation().getName());
		if(station == null)throw new Exception("La estacion no se encuentra");

		if(!validationsStripe(alertDto.getLstStripe())) throw new Exception ("La lista de la franja horaria no es correcta");
		if(!validationsDays(alertDto.getLstDays())) throw new Exception ("La lista de dias no es correcta");

		rainAlert.get().setStation(station);

		Set<User> lstUser = new HashSet<>();

		for(UserDTO u : alertDto.getUsers()) {
			User aux = userRepository.findById(u.getId());
			if(aux == null || aux.isEnable() == false) throw new Exception("No se ha encontrado el usuario con el id: "+ u.getId());
			lstUser.add(aux);
		}

		rainAlert.get().setStation(station);
		rainAlert.get().setUsers(lstUser);
		rainAlert.get().setLstDays(passageListStringToString(alertDto.getLstDays()));
		rainAlert.get().setLstStripe(passageListStringToString(alertDto.getLstStripe()));
		rainAlert.get().setIntervalMinutes(alertDto.getIntervalMinutes());
		rainAlert.get().setMillimeters(alertDto.getMillimeters());
		
		Frequency frequency = frequencyRepository.findById(alertDto.getFrequency().getId());
		if(frequency == null) throw new Exception("La frecuencia no se encuentra");
		rainAlert.get().setFrequency(frequency);

		iAlertRepository.save(rainAlert.get());

		return true;
	}

	public String validationsAlertWindDto(WindAlertDto alertDto){
		String info = "";
		if(!validationsDays(alertDto.getLstDays())) {
			info = "La lista de dias no es correcta";
		}
		if(!validationsStripe(alertDto.getLstStripe())) {
			info = "La lista de la franja horaria no es correcta";
		}
		if(!validationsDirection(alertDto.getLstDirection())){
			info = "La lista de direcciones no es correcta";
		}

		return info;
	}

	//valida que los dias enviados se mantengan en el rango
	public boolean validationsDays(List<String> lstDays) {
		boolean valid = true;
		if (!lstDays.isEmpty() || !(lstDays.size() > 7)) {
			int x = 0;
			while(x < lstDays.size() && valid == true) {
				int dia = Integer.parseInt(lstDays.get(x));
				if(!(dia >= 1 && dia <= 7)) {
					valid = false;
				}
				x++;
			}  
		}
		return valid;
	}

	//valida que la lista de franja horaria enviada se mantengan en el rango
	public boolean validationsStripe(List<String> lstStripe) {
		boolean valid = true;
		if (!lstStripe.isEmpty() || !(lstStripe.size() > 3) ) {
			int x = 0;
			while(x < lstStripe.size() && valid == true) {
				if(!lstStripe.get(x).equalsIgnoreCase("M") && !lstStripe.get(x).equalsIgnoreCase("T") && !lstStripe.get(x).equalsIgnoreCase("N")) {
					valid = false;
				}
				x++;
			}  
		}
		return valid;
	}

	//valida que las direcciones enviada se mantengan en el rango
	public boolean validationsDirection(List<String> lstDirection) {
		boolean valid = true;
		if (!lstDirection.isEmpty()) {
			int x = 0;
			while(x < lstDirection.size() && valid == true) {
				int direction = Integer.parseInt(lstDirection.get(x));
				if(!(direction >= 0 && direction <= 360)) {
					valid = false;
				}
				x++;
			}  
		}
		return valid;
	}


	@Override
	public boolean deleteAlert(int id) throws Exception {
		boolean removed = false;

		RainAlert alertR = iAlertRepository.rainAlertFindById(id);

		try {
			if (alertR == null) {
				Optional<WindAlert> alert = iAlertRepository.windFindById(id);
				WindAlert alertW = alert.orElseThrow(() -> new NoSuchElementException("Alerta no encontrada para el ID: " + id));
				alertW.setEnabled(false);
				iAlertRepository.saveAndFlush(alertW);
				removed = true;
			} else {
				alertR.setEnabled(false);
				iAlertRepository.saveAndFlush(alertR);
				removed = true;
			}
		} catch (Exception e) {
			logger.error("Metodo: delete - Ocurrio un error al borrar una alerta: " + e.getMessage());
			removed = false;
		}

		return removed;
	}

	@Override
	public void procesoControlAlertas()
	{
		iAlertRepository.controlAlertas();
	}

}
