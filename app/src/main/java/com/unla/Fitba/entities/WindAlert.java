package com.unla.Fitba.entities;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@Table(name="winds_alert")
public class WindAlert extends Alert{
	
	@Column(name="min_intensity", nullable=false)
	private double minIntensity;
	
	@Column(name="max_intensity", nullable=false)
	private double maxIntensity;
	
	@Column(name="lst_direction", nullable=false, length=250)
	private String lstDirection;
	
	@Column(name="amount", nullable=false)
	private int amount;

	public WindAlert(User user, Set<User> users, Station station, double minIntensity,
			double maxIntensity, int amount, String lstDays, String lstStripe, Frequency frequency) {
		super(user, users, station,  lstDays, lstStripe,frequency);
		this.minIntensity = minIntensity;
		this.maxIntensity = maxIntensity;
		this.amount = amount;
	}
	
	public WindAlert(int id, User user, Set<User> users, Station station, double minIntensity,
			double maxIntensity, int amount, String lstDays, String lstStripe, Frequency frequency) {
		super(id, user, users, station,  lstDays, lstStripe,frequency);
		this.minIntensity = minIntensity;
		this.maxIntensity = maxIntensity;
		this.amount = amount;
	}
	
}
