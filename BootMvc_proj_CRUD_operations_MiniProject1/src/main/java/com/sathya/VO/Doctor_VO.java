package com.sathya.VO;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor_VO {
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
}


