package com.cluster.ems.mapper;

import com.cluster.ems.dto.PayrollDto;
import com.cluster.ems.entity.Employee;
import com.cluster.ems.entity.Payroll;
import com.cluster.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Component;

@Component
public class PayrollMapper {

    private final EmployeeRepository employeeRepository;

    public PayrollMapper(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Payroll toEntity(PayrollDto dto) {
        Payroll payroll = new Payroll();
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + dto.getEmployeeId()));
        payroll.setEmployee(employee);
        payroll.setBasicSalary(dto.getBasicSalary());
        payroll.setBonus(dto.getBonus());
        payroll.setDeductions(dto.getDeductions());
        return payroll; // netPay auto-calculated
    }

    public PayrollDto toDto(Payroll payroll) {
        PayrollDto dto = new PayrollDto();
        dto.setEmployeeId(payroll.getEmployee().getId());
        dto.setBasicSalary(payroll.getBasicSalary());
        dto.setBonus(payroll.getBonus());
        dto.setDeductions(payroll.getDeductions());
        return dto;
    }
}
