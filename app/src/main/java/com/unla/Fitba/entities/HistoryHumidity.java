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
@Table(name="history_humidity")
public class HistoryHumidity {
	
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
	private int year;
	
	@Column(name="january_humidity", nullable=false)
	private Double januaryHumidity;
	
	@Column(name="february_humidity", nullable=false)
	private Double februaryHumidity;
	
	@Column(name="march_humidity", nullable=false)
	private Double marchHumidity;
	
	@Column(name="april_humidity", nullable=false)
	private Double aprilHumidity;
	
	@Column(name="may_humidity", nullable=false)
	private Double mayHumidity;
	
	@Column(name="june_humidity", nullable=false)
	private Double juneHumidity;
	
	@Column(name="july_humidity", nullable=false)
	private Double julyHumidity;
	
	@Column(name="august_humidity", nullable=false)
	private Double augustHumidity;
	
	@Column(name="september_humidity", nullable=false)
	private Double septemberHumidity;
	
	@Column(name="october_humidity", nullable=false)
	private Double octoberHumidity;
	
	@Column(name="november_humidity", nullable=false)
	private Double novemberHumidity;
	
	@Column(name="december_humidity", nullable=false)
	private Double decemberHumidity;
	
	@Column(name="annual_humidity", nullable=false)
	private Double annualHumidity;
}
