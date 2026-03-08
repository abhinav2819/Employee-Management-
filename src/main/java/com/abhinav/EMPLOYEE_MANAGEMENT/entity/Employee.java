package com.abhinav.EMPLOYEE_MANAGEMENT.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	private Long id;
	private String email;
	private String name;
}
