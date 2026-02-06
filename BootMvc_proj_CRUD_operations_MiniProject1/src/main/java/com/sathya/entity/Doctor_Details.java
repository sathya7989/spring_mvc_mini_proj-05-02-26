package com.sathya.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor_Details implements Serializable
{
	@Id
	@SequenceGenerator(name="gen1_sathya",sequenceName = "seq1_sathya",initialValue = 100,allocationSize = 1)
	@GeneratedValue(generator = "gen1_sathya",strategy = GenerationType.SEQUENCE)
	private Integer doc_id;
	
	@Column(length=30)
	private String doc_name;
	@Column(length=30)
	private String doc_addrs;
	@Column(length=30)
	private String doc_specialization;
	@Column(length=30)
	private Double doc_sal;
	
	//meta data properties
	@Column(length=30)
	private String createdBy;
	@Column(length=30)
	private String updatedBy;
	
	@CreationTimestamp
	@Column(length=30)
	private LocalDateTime createdAt;
	@UpdateTimestamp
	@Column(length=30)
	private LocalDateTime updatedAt;
	@Version
	@Column(length=30)
	private Integer updateCount;
	
	

}
