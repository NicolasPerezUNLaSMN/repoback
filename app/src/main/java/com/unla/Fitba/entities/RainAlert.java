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
@Table(name="rains_alert")
public class RainAlert extends Alert{
	
	@Column(name="millimeters", nullable=false)
	private double millimeters;
	
	@Column(name="interval_minutes", nullable=false)
	private int intervalMinutes;

	public RainAlert(User user, Set<User> users, Station station, double millimeters,
			int intervalMinutes, String lstDays, String lstStripe, Frequency frequency) {
		super(user, users, station, lstDays, lstStripe,frequency);
		this.millimeters = millimeters;
		this.intervalMinutes = intervalMinutes;
	}
	
	public RainAlert(int id,User user, Set<User> users, Station station, double millimeters,
			int intervalMinutes, String lstDays, String lstStripe, Frequency frequency) {
		super(id, user, users, station, lstDays, lstStripe,frequency);
		this.millimeters = millimeters;
		this.intervalMinutes = intervalMinutes;
	}
	
}
