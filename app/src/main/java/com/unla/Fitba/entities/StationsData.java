package com.unla.Fitba.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Setter
@Getter
@NoArgsConstructor @AllArgsConstructor
@Table(name="stations_data")
public class StationsData {
	
	public StationsData(LocalDate date, LocalTime time, double temperature, double humidity,
			double dewPoint, double windSpeed, String windDirection, double maximumSpeed, String maximumDirection,
			double thermalSensation, double bar, double rain, double rainIntensity, boolean enabled, Station station) {
		super();
		this.date = date;
		this.time = time;
		this.temperature = temperature;
		this.humidity = humidity;
		this.dewPoint = dewPoint;
		this.windSpeed = windSpeed;
		this.windDirection = windDirection;
		this.maximumSpeed = maximumSpeed;
		this.maximumDirection = maximumDirection;
		this.thermalSensation = thermalSensation;
		this.bar = bar;
		this.rain = rain;
		this.rainIntensity = rainIntensity;
		this.enabled = enabled;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name="id_station", nullable=false)
	private Station station;
	
	@Column(name="date")
	private LocalDate date;
	
	@Column(name="time")
	private LocalTime time;
	
	@Column(name="temperature")
	private double temperature;
	
	@Column(name="humidity")
	private double humidity;
	
	@Column(name="dew_point")
	private double dewPoint;
	
	@Column(name="wind_speed")
	private double windSpeed;
	
	@Column(name="wind_direction")
	private String windDirection;

	@Column(name="maximum_speed")
	private double maximumSpeed;
	
	@Column(name="maximum_direction")
	private String maximumDirection;
	
	@Column(name="thermal_sensation")
	private double thermalSensation;
	
	@Column(name="bar")
	private double bar;
	
	@Column(name="rain")
	private double rain;
	
	@Column(name="rain_intensity")
	private double rainIntensity;
	
	@Column(name="created_at")
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	@Column(name = "updated_at")
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	
	@Column(name = "enabled")
	private boolean enabled;
}
