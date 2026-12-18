package com.eva.healthInsurance.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "claim_details")
public class Claim {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="claim_id")
	private Long id;
	
	@Column(name = "claim_description")
	private String claimDescription;
	
	@Column(name = "claim_amount")
	private Double claimAmount;
	
	@Column(name = "reqest_date")
	private Date requestDate;
	
	@Column(name = "settled_date")
	private Date settledDate;
	
	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;

}
