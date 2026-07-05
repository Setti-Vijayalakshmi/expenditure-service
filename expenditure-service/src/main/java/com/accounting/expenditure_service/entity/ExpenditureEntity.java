package com.accounting.expenditure_service.entity;

import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ExpenditureDetails" )
@Data

public class ExpenditureEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private Long userId; //Links to user
	
	@Column(nullable = false)
	private Double amount;
	
	@Column(nullable = false)
	private String category; 
	
	@Column
	private String description;
	
	@Column(nullable = false)
	private String paymentMode; //cash,card,upi
	
	@CreationTimestamp
	@Column()
	private Date date;
	
	@Column()
	private String month;

}
