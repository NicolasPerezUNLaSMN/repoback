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
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@Table(name="Stations_raw_data")
public class StationsRawData {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="bar", nullable=true)
	private double bar;

	@Column(name="date", nullable=true)
	private LocalDate date;

	@Column(name="dew_point", nullable=true)
	private double dewPoint;

	@Column(name="enabled",columnDefinition = "boolean default true")
	private boolean enabled;

	@Column(name="humidity", nullable=true)
	private double humidity;

	@Column(name="maximum_direction", nullable=true)
	private String maximumDirection;

	@Column(name="maximum_speed", nullable=true)
	private double maximumSpeed;

	@Column(name="rain", nullable=true)
	private double rain;

	@Column(name="rain_intensity", nullable=true)
	private double rainIntensity;

	@Column(name="temperature", nullable=true)
	private double temperature;

	@Column(name="thermal_sensation", nullable=true)
	private double thermalSensation;

	@Column(name="time", nullable=true)
	private LocalTime time;

	@Column(name="wind_direction", nullable=true)
	private String windDirection;

	@Column(name="wind_speed", nullable=true)
	private double windSpeed;
	
	
	@ManyToOne
	@JoinColumn(name="id_station", nullable=false)
	private Station station;

	@Column(name="processed_at", nullable=true)
	private LocalDateTime processedAt;

	@Column(name="error_description", nullable=true)
	private String errorDescription;

	@Column(name="processed", columnDefinition = "boolean default false")
	private boolean processed;
	
	@UpdateTimestamp
	@Column(name="updated_at", nullable=true)
	private LocalDate updatedAt;
	
	@Column(name="created_at")
	@CreationTimestamp
	private LocalDateTime createdAt;
}
