package com.abhinav.EMPLOYEE_MANAGEMENT.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abhinav.EMPLOYEE_MANAGEMENT.entity.Employee;

@Repository
public interface Employee_repo extends JpaRepository<Employee, Long>  {

}
