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
@Table(name="history_pressure")
public class HistoryPressure {
	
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
	
	@Column(name="january_pressure", nullable=false)
	private Double januaryPressure;
	
	@Column(name="february_pressure", nullable=false)
	private Double februaryPressure;
	
	@Column(name="march_pressure", nullable=false)
	private Double marchPressure;
	
	@Column(name="april_pressure", nullable=false)
	private Double aprilPressure;
	
	@Column(name="may_pressure", nullable=false)
	private Double mayPressure;
	
	@Column(name="june_pressure", nullable=false)
	private Double junePressure;
	
	@Column(name="july_pressure", nullable=false)
	private Double julyPressure;
	
	@Column(name="august_pressure", nullable=false)
	private Double augustPressure;
	
	@Column(name="september_pressure", nullable=false)
	private Double septemberPressure;
	
	@Column(name="october_pressure", nullable=false)
	private Double octoberPressure;
	
	@Column(name="november_pressure", nullable=false)
	private Double novemberPressure;
	
	@Column(name="december_pressure", nullable=false)
	private Double decemberPressure;
	
	@Column(name="annual_pressure", nullable=false)
	private Double annual_pressure;
}
