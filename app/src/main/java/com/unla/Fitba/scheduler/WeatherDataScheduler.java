package com.unla.Fitba.scheduler;

import com.unla.Fitba.entities.Station;
import com.unla.Fitba.entities.Message;
import com.unla.Fitba.services.implementations.StationService;
import com.unla.Fitba.service.MessageService;
import com.unla.Fitba.service.WeatherDataService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
public class WeatherDataScheduler {
    
    private static final Logger logger = LoggerFactory.getLogger(WeatherDataScheduler.class);
    
    @Autowired
    private StationService stationService;
    
    @Autowired
    private MessageService messageService;
    
    @Autowired
    private WeatherDataService weatherDataService;
    
    private final AtomicBoolean isCronRunning = new AtomicBoolean(false);
    
    @Scheduled(fixedDelayString = "${CRON_JOB}")
    public void processWeatherData() {
        if (isCronRunning.getAndSet(true)) {
            logger.warn("Cron actualmente en ejecución");
            return;
        }
        
        try {
            logger.info("Ejecutando cron...");
            
            List<Station> stations = stationService.findAll();
            
            if (stations == null || stations.isEmpty()) {
                throw new RuntimeException("Sin estaciones");
            }
            
            for (Station station : stations) {
                List<Message> stationMessages = messageService.getMessagesStation(
                    (long) station.getId(), station.getLastDataUpdate());
                
                weatherDataService.processData(station, stationMessages);
            }
            
        } catch (Exception e) {
            logger.error("Error al obtener las estaciones de la base de datos: {}", e.getMessage());
        } finally {
            isCronRunning.set(false);
        }
    }
}