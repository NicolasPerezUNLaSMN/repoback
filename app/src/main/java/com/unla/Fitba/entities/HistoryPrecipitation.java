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
@Table(name="history_precipitation")
public class HistoryPrecipitation {
	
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
	private Double year;
	
	@Column(name="january_precipitation", nullable=false)
	private Double januaryPrecipitation;
	
	@Column(name="february_precipitation", nullable=false)
	private Double februaryPecipitation;
	
	@Column(name="march_precipitation", nullable=false)
	private Double marchPrecipitation;
	
	@Column(name="april_precipitation", nullable=false)
	private Double aprilPrecipitation;
	
	@Column(name="may_precipitation", nullable=false)
	private Double mayPrecipitation;
	
	@Column(name="june_precipitation", nullable=false)
	private Double junePrecipitation;
	
	@Column(name="july_precipitation", nullable=false)
	private Double julyPrecipitation;
	
	@Column(name="august_precipitation", nullable=false)
	private Double augustPrecipitation;
	
	@Column(name="september_precipitation", nullable=false)
	private Double septemberPrecipitation;
	
	@Column(name="october_precipitation", nullable=false)
	private Double octoberPrecipitation;
	
	@Column(name="november_precipitation", nullable=false)
	private Double novemberPrecipitation;
	
	@Column(name="december_precipitation", nullable=false)
	private Double decemberPrecipitation;
	
	@Column(name="annual_precipitation", nullable=false)
	private Double annualPrecipitation;
}
