package com.unla.Fitba.entities;

import java.time.LocalDate;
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
@Table(name="history_temperature")
public class HistoryTemperature {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@CreationTimestamp
	@Column(name="created_at", nullable=false)
	private LocalDate createdAt;
	
	@UpdateTimestamp
	@Column(name="updated_at", nullable=false)
	private LocalDate updatedAt;
	
	@ManyToOne
	@JoinColumn(name="id_station", nullable=false)
	private Station station;
	
	@Column(name="year", nullable=false)
	private double year;
	
	@Column(name="january_temperature_med", nullable=false)
	private Double januaryTemperatureMed;
	
	@Column(name="january_temperature_max", nullable=false)
	private Double januaryTemperatureMax;
	
	@Column(name="january_temperature_min", nullable=false)
	private Double januaryTemperatureMin;
	
	@Column(name="february_temperature_med", nullable=false)
	private Double februaryTemperatureMed;
	
	@Column(name="february_temperature_max", nullable=false)
	private Double februaryTemperatureMax;
	
	@Column(name="february_temperature_min", nullable=false)
	private Double februaryTemperatureMin;
	
	@Column(name="march_temperature_med", nullable=false)
	private Double marchTemperatureMed;
	
	@Column(name="march_temperature_max", nullable=false)
	private Double marchTemperatureMax;
	
	@Column(name="march_temperature_min", nullable=false)
	private Double marchTemperatureMin;
	
	@Column(name="april_temperature_med", nullable=false)
	private Double aprilTemperatureMed;
	
	@Column(name="april_temperature_max", nullable=false)
	private Double aprilTemperatureMax;
	
	@Column(name="april_temperature_min", nullable=false)
	private Double aprilTemperatureMin;
	
	@Column(name="may_temperature_med", nullable=false)
	private Double mayTemperatureMed;
	
	@Column(name="may_temperature_max", nullable=false)
	private Double mayTemperatureMax;
	
	@Column(name="may_temperature_min", nullable=false)
	private Double mayTemperatureMin;
	
	@Column(name="june_temperature_med", nullable=false)
	private Double juneTemperatureMed;
	
	@Column(name="june_temperature_max", nullable=false)
	private Double juneTemperatureMax;
	
	@Column(name="june_temperature_min", nullable=false)
	private Double juneTemperatureMin;
	
	@Column(name="july_temperature_med", nullable=false)
	private Double julyTemperatureMed;
	
	@Column(name="july_temperature_max", nullable=false)
	private Double julyTemperatureMax;
	
	@Column(name="july_temperature_min", nullable=false)
	private Double julyTemperatureMin;
	
	@Column(name="august_temperature_med", nullable=false)
	private Double augustTemperatureMed;
	
	@Column(name="august_temperature_max", nullable=false)
	private Double augustTemperatureMax;
	
	@Column(name="august_temperature_min", nullable=false)
	private Double augustTemperatureMin;
	
	@Column(name="september_temperature_med", nullable=false)
	private Double septemberTemperatureMed;
	
	@Column(name="september_temperature_max", nullable=false)
	private Double septemberTemperatureMax;
	
	@Column(name="september_temperature_min", nullable=false)
	private Double septemberTemperatureMin;
	
	@Column(name="october_temperature_med", nullable=false)
	private Double octoberTemperatureMed;
	
	@Column(name="october_temperature_max", nullable=false)
	private Double octoberTemperatureMax;
	
	@Column(name="october_temperature_min", nullable=false)
	private Double octoberTemperatureMin;
	
	@Column(name="november_temperature_med", nullable=false)
	private Double novemberTemperatureMed;
	
	@Column(name="november_temperature_max", nullable=false)
	private Double novemberTemperatureMax;
	
	@Column(name="november_temperature_min", nullable=false)
	private Double novemberTemperatureMin;
	
	@Column(name="december_temperature_med", nullable=false)
	private Double decemberTemperatureMed;
	
	@Column(name="december_temperature_max", nullable=false)
	private Double decemberTemperatureMax;
	
	@Column(name="december_temperature_min", nullable=false)
	private Double decemberTemperatureMin;
	
	@Column(name="annual_temperature_med", nullable=false)
	private Double annualTemperatureMed;
	
	@Column(name="annual_temperature_max", nullable=false)
	private Double annualTemperatureMax;
	
	@Column(name="annual_temperature_min", nullable=false)
	private Double annualTemperatureMin;
}
