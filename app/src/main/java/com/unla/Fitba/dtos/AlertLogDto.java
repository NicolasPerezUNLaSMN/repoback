package com.unla.Fitba.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Data
@NoArgsConstructor @AllArgsConstructor
@Setter
@Getter
@ToString
public class AlertLogDto {
	
	private AlertDto alert;
	
	private int id;
	
	private LocalDateTime triggeredOn;
	
	private boolean resolved;
	private boolean sent;
	
	private LocalDateTime resolvedAt;
	private LocalDateTime sentAt;
	
	public AlertLogDto(LocalDateTime triggeredOn,boolean resolved,LocalDateTime resolvedAt,boolean sent,LocalDateTime sentAt,AlertDto alert) {
		this.triggeredOn = triggeredOn;
		this.resolved = resolved;
		this.resolvedAt = resolvedAt;
		this.sent = sent;
		this.sentAt = sentAt;
		this.alert = alert;
	}
}
