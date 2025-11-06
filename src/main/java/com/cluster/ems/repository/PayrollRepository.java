package com.cluster.ems.repository;

import com.cluster.ems.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    // You can add custom queries here if needed
}
