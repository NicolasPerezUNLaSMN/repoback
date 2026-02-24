package com.unla.Fitba.entities;

import java.time.LocalDateTime;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Inheritance(strategy=InheritanceType.JOINED)
@Data
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@Table(name="alerts")
public abstract class Alert {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected int id;
	
	@ManyToOne
	@JoinColumn(name="id_user", nullable=true)
	protected User user;
	
	@ManyToOne
	@JoinColumn(name="id_frequency", nullable=true)
	protected Frequency frequency;
	
	@Size(min=1)
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "alerts_users", joinColumns=@JoinColumn(name="id_alert"),
	inverseJoinColumns=@JoinColumn(name="id_user"))
	protected Set<User> users;
	
	@ManyToOne
	@JoinColumn(name="id_station", nullable=true)
	protected Station station;
	
	@Column(name="lst_days", nullable=false, length=250)
	protected String lstDays;
	
	@Column(name="lst_stripe", nullable=false, length=250)
	protected String lstStripe;
	
	@Column(name="enabled", nullable=false)
	protected boolean enabled;
	
	@CreationTimestamp
	@Column(name="created_at", nullable=false)
	protected LocalDateTime createdAt;
	
	@UpdateTimestamp
	@Column(name="updated_at", nullable=false)
	protected LocalDateTime updatedAt;

	public Alert(User user,Set<User> users, Station station, String lstDays, String lstStripe, Frequency frequency) {
		super();
		this.user = user;
		this.users = users;
		this.station = station;
		this.lstDays = lstDays;
		this.lstStripe = lstStripe;
	}
	
	public Alert(int id,User user,Set<User> users, Station station, String lstDays, String lstStripe,Frequency frequency) {
		super();
		this.id = id;
		this.user = user;
		this.users = users;
		this.station = station;
		this.lstDays = lstDays;
		this.lstStripe = lstStripe;
	}
	
}
