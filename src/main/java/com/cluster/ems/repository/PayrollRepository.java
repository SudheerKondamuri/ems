package com.cluster.ems.repository;

import com.cluster.ems.entity.Payroll;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    Page<Payroll> findByEmployee_Id(Long employeeId, Pageable pageable);
//    Page<Payroll> findAll(Pageable pageable);
}
