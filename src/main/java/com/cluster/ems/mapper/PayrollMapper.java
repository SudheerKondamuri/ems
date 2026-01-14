package com.cluster.ems.mapper;

import com.cluster.ems.dto.PayrollDto;
import com.cluster.ems.entity.Employee;
import com.cluster.ems.entity.Payroll;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PayrollMapper {

    public PayrollDto toDTO(Payroll payroll) {
        if (payroll == null) return null;
        PayrollDto dto = new PayrollDto();
        dto.setCheckId(payroll.getCheckId());
        // Null-safe handling for employee
        if (payroll.getEmployee() != null) {
            dto.setEmployeeId(payroll.getEmployee().getId());
        } else {
            dto.setEmployeeId(null);
        }
        dto.setBasicSalary(payroll.getBasicSalary());
        dto.setBonus(payroll.getBonus());
        dto.setDeductions(payroll.getDeductions());
        dto.setNetPay(payroll.getNetPay());
        dto.setCheckDate(payroll.getCheckDate());
        return dto;
    }

    public Payroll toEntity(PayrollDto dto, Employee employee) {
        if (dto == null) return null;
        Payroll payroll = new Payroll();
        payroll.setCheckId(dto.getCheckId());
        payroll.setEmployee(employee);
        payroll.setBasicSalary(dto.getBasicSalary());
        payroll.setBonus(dto.getBonus());
        payroll.setDeductions(dto.getDeductions());
        payroll.calculateNetPay();
        if (dto.getCheckDate() != null) {
            payroll.setCheckDate(dto.getCheckDate());
        } else {
            payroll.setCheckDate(LocalDate.now());
        }
        return payroll;
    }
}
