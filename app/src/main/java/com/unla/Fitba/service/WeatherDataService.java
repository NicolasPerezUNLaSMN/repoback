package com.unla.Fitba.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unla.Fitba.entities.Station;
import com.unla.Fitba.entities.Message;
import com.unla.Fitba.repositories.IRawStationDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class WeatherDataService {
    
    private static final Logger logger = LoggerFactory.getLogger(WeatherDataService.class);
    
    @Autowired
    private IRawStationDataRepository rawStationDataRepository;
    
    @Autowired
    private WeatherDataUtils weatherDataUtils;
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    public void processData(Station station, List<Message> stationMessages) {
        if (stationMessages == null || stationMessages.isEmpty()) {
            logger.warn("Sin mensajes estación: [{}] | Actualizado al [{}]", 
                       station.getId() + " " + station.getName(), station.getLastDataUpdate());
            return;
        }
        
        logger.info("Procesando mensajes estación: [{}] | Ultimo [{}]", 
                   station.getId() + " " + station.getName(), 
                   !stationMessages.isEmpty() ? stationMessages.get(0).getCreatedAt() : "N/A");
        
        for (Message message : stationMessages) {
            try {
                JsonNode messageJson = objectMapper.readTree(message.getAwsData());
                JsonNode messageData = messageJson.get("DATA");
                
                insertData(messageData, message, station.getId());
                
                LocalDate fecha = message.getCreatedAt().toLocalDate();
                LocalTime hora = message.getCreatedAt().toLocalTime();
                logger.info("Mensaje insertado station-> {} {} {}", station.getId(), fecha, hora);
                           
            } catch (Exception e) {
                logger.error("Error al procesar el mensaje: {}", e.getMessage());
                continue;
            }
        }
    }
    
    private void insertData(JsonNode messageData, Message message, int stationId) {
        LocalDate fecha = message.getCreatedAt().toLocalDate(); 
        LocalTime hora = message.getCreatedAt().toLocalTime();

        String vientoDireccion = weatherDataUtils.gradosADireccionViento(messageData, 14, 0); // current wind direction - current
        String direccionMaxima = weatherDataUtils.gradosADireccionViento(messageData, 18, 0); // wind gust direción - current
        Double lluviaIntensidad = weatherDataUtils.safeParseFloat(messageData, 36, 4); // rain - 1hour
        Double vientoVelocidad = weatherDataUtils.safeParseFloat(messageData, 13, 0); // current wind speed - current
        Double humedad = weatherDataUtils.safeParseFloat(messageData, 9, 0); // Outside hum - current
        Double velocidadMaxima = weatherDataUtils.safeParseFloat(messageData, 17, 0); // 10 min wind gust - current
        Double lluvia = weatherDataUtils.safeParseFloat(messageData, 21, 0); // Rain Rate - Current
        Double temperatura = weatherDataUtils.safeParseFloat(messageData, 1, 0); // Outside temp - Current 
        Double sensacionTermica = weatherDataUtils.safeParseFloat(messageData, 5, 0);  // Heat Index - Current
        Double puntoRocio = weatherDataUtils.safeParseFloat(messageData, 12, 1); // dew point - current
        Double presion = weatherDataUtils.safeParseFloat(messageData, 19, 0); // barometer - current
        Double indiceThw = weatherDataUtils.safeParseFloat(messageData, 6, 0);  // THW Index - Current
        Double lluvia24hs = weatherDataUtils.safeParseFloat(messageData, 36, 5); // Rain - 24 H
        Double lluviaTormenta = weatherDataUtils.safeParseFloat(messageData, 36, 1); // Rain - Storm
        Double lluviaMes = weatherDataUtils.safeParseFloat(messageData, 36, 2);  // Rain - Monthly
        Double lluviaAnio = weatherDataUtils.safeParseFloat(messageData, 36, 3); // Rain - Yearly
        Double lluviaHora = weatherDataUtils.safeParseFloat(messageData, 36, 4);  // Rain - Hourly
        Double lluviaDia = weatherDataUtils.safeParseFloat(messageData, 36, 0); // Rain - Daily
        
        rawStationDataRepository.insertarData(stationId, fecha, hora, vientoDireccion, vientoVelocidad, humedad, direccionMaxima, velocidadMaxima, lluvia, lluviaIntensidad, temperatura, sensacionTermica, puntoRocio, presion, indiceThw, lluvia24hs, lluviaTormenta, lluviaMes, lluviaAnio, lluviaHora, lluviaDia);
    }

}