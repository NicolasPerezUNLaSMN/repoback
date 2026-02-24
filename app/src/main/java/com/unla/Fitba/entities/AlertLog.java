package com.unla.Fitba.entities;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@Table(name="alerts_log")
@ToString
public class AlertLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="id_alert", nullable=false)
	private Alert alert;
	
	@CreationTimestamp
	@Column(name="triggered_on", nullable=false)
	private LocalDateTime triggeredOn;
	
	@Column(name="sent")
	private boolean sent;
	
	@Column(name="sent_at")
	private LocalDateTime sentAt;
	
	@Column(name="resolved", nullable=false)
	private boolean resolved;
	
	@Column(name="resolved_at", nullable=true)
	private LocalDateTime resolvedAt;
}
