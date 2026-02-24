package com.unla.Fitba.entities;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
@Table(name="variables")
public class Variable {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="name", nullable=false)
	private String name;
	
	@Column(name="unit", nullable=false)
	private String unit;
	
	@Column(name="rank_since", nullable=false)
	private double rankSince;
	
	@Column(name="rank_until", nullable=false)
	private double rankUntil;
	
	@Column(name="space", nullable=false)
	private double space;
	
	@Column(name="var_default", nullable=false)
	private double varDefault;
	
	@Column(name="enabled", nullable=false)
	private boolean enabled;
	
	@CreationTimestamp
	@Column(name="created_at", nullable=false)
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	@Column(name="updated_at", nullable=false)
	private LocalDateTime updatedAt;
}
