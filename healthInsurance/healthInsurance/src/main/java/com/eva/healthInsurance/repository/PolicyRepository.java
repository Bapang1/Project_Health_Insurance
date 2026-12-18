package com.eva.healthInsurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eva.healthInsurance.entity.Policy;

public interface PolicyRepository extends JpaRepository<Policy, Long> {

}
