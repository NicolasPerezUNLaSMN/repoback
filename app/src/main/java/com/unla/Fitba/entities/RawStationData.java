package com.unla.Fitba.entities;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "stations_raw_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RawStationData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "id_station")
    private Long stationId;
    
    @Column(name = "date")
    private LocalDate date;
    
    @Column(name = "time")
    private LocalTime time;
    
    @Column(name = "wind_direction")
    private String windDirection;
    
    @Column(name = "wind_speed")
    private Double windSpeed;
    
    @Column(name = "humidity")
    private Double humidity;
    
    @Column(name = "maximum_direction")
    private String maximumDirection;
    
    @Column(name = "maximum_speed")
    private Double maximumSpeed;
    
    @Column(name = "rain")
    private Double rain;
    
    @Column(name = "rain_intensity")
    private Double rainIntensity;
    
    @Column(name = "temperature")
    private Double temperature;
    
    @Column(name = "thermal_sensation")
    private Double thermalSensation;
    
    @Column(name = "dew_point")
    private Double dewPoint;
    
    @Column(name = "bar")
    private Double pressure;
    
    @Column(name = "thw_index")
    private Double thwIndex;
    
    @Column(name = "24hs_rain")
    private Double rain24hs;
    
    @Column(name = "storm_rain")
    private Double stormRain;
    
    @Column(name = "month_rain")
    private Double monthRain;
    
    @Column(name = "year_rain")
    private Double yearRain;
    
    @Column(name = "1hour_rain")
    private Double hourRain;
    
    @Column(name = "daily_rain")
    private Double dailyRain;
    
    @Column(name = "enabled")
    private Boolean enabled;
    
    @Column(name = "processed")
    private Boolean processed;
    
    @Column(name = "processed_at")
    private LocalDateTime processedAt;
    
    @Column(name = "error_description")
    private String errorDescription;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}