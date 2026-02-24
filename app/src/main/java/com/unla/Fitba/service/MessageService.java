package com.unla.Fitba.service;

import com.unla.Fitba.entities.Message;
import com.unla.Fitba.repositories.IMessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {
    
    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);
    
    @Autowired
    private IMessageRepository messageRepository;
    
    /**
     * Obtiene los mensajes de una estación específica desde una fecha determinada
     * Replica la funcionalidad de getMessagesStation del script JS
     * 
     * @param stationId ID de la estación
     * @param lastDataUpdate Fecha desde la cual obtener los mensajes (puede ser null)
     * @return Lista de mensajes ordenados por fecha de creación ascendente, limitado a 100
     */
    public List<Message> getMessagesStation(Long stationId, LocalDateTime lastDataUpdate) {
        logger.debug("Trayendo todos los mensajes a partir de {}", 
                    lastDataUpdate != null ? lastDataUpdate : "inicio de los tiempos");
        
        List<Message> messages;
        
        if (lastDataUpdate != null) {
            messages = messageRepository.findByStationIdAndCreatedAtAfterOrderByCreatedAtAsc(stationId, lastDataUpdate);
        } else {
            messages = messageRepository.findByStationIdOrderByCreatedAtAsc(stationId);
        }
        
        // Limitar a 100 mensajes como en el JS original
        if (messages.size() > 100) {
            messages = messages.subList(0, 100);
        }
        
        return messages;
    }
}