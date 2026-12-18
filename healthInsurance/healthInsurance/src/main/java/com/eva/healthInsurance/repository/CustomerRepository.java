package com.eva.healthInsurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eva.healthInsurance.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
