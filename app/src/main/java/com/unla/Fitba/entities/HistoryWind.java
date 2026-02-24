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
@Table(name="history_wind")
public class HistoryWind {
	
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
	
	@Column(name="january_wind_speed", nullable=false)
	private Double januaryWindSpeed;
	
	@Column(name="january_wind_direction", nullable=false)
	private String januaryWindDirection;
	
	@Column(name="february_wind_speed", nullable=false)
	private Double februaryWindSpeed;
	
	@Column(name="february_wind_direction", nullable=false)
	private String februaryWindDirection;
	
	@Column(name="march_wind_speed", nullable=false)
	private Double marchWindSpeed;
	
	@Column(name="march_wind_direction", nullable=false)
	private String marchWindDirection;

	@Column(name="april_wind_speed", nullable=false)
	private Double aprilWindSpeed;
	
	@Column(name="april_wind_direction", nullable=false)
	private String aprilWindDirection;
	
	@Column(name="may_wind_speed", nullable=false)
	private Double mayWindSpeed;
	
	@Column(name="may_wind_direction", nullable=false)
	private String mayWindDirection;
	
	@Column(name="june_wind_speed", nullable=false)
	private Double juneWindSpeed;
	
	@Column(name="june_wind_direction", nullable=false)
	private String juneWindDirection;
	
	@Column(name="july_wind_speed", nullable=false)
	private Double julyWindSpeed;
	
	@Column(name="july_wind_direction", nullable=false)
	private String julyWindDirection;
	
	@Column(name="august_wind_speed", nullable=false)
	private Double augustWindSpeed;
	
	@Column(name="august_wind_direction", nullable=false)
	private String augustWindDirection;
	
	@Column(name="september_wind_speed", nullable=false)
	private Double septemberWindSpeed;
	
	@Column(name="september_wind_direction", nullable=false)
	private String septemberWindDirection;
	
	@Column(name="october_wind_speed", nullable=false)
	private Double octoberWindSpeed;
	
	@Column(name="october_wind_direction", nullable=false)
	private String octoberWindDirection;
	
	@Column(name="november_wind_speed", nullable=false)
	private Double novemberWindSpeed;
	
	@Column(name="november_wind_direction", nullable=false)
	private String novemberWindDirection;
	
	@Column(name="december_wind_speed", nullable=false)
	private Double decemberWindSpeed;
	
	@Column(name="december_wind_direction", nullable=false)
	private String decemberWindDirection;
	
	@Column(name="annual_wind_speed", nullable=false)
	private Double annualWindSpeed;
	
	@Column(name="annual_wind_direction", nullable=false)
	private String annualWindDirection;
}
