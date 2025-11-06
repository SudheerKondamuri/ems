package com.cluster.ems.service;

import com.cluster.ems.dto.PayrollDto;
import com.cluster.ems.entity.Employee;
import com.cluster.ems.entity.Payroll;
import com.cluster.ems.mapper.PayrollMapper;
import com.cluster.ems.repository.EmployeeRepository;
import com.cluster.ems.repository.PayrollRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@Transactional
public class PayrollService {

    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;
    private final PayrollMapper payrollMapper;

    public PayrollService(PayrollRepository payrollRepository,
                          EmployeeRepository employeeRepository,
                          PayrollMapper payrollMapper) {
        this.payrollRepository = payrollRepository;
        this.employeeRepository = employeeRepository;
        this.payrollMapper = payrollMapper;
    }

    public List<Payroll> getAllPayrolls() {
        return payrollRepository.findAll();
    }

    public Payroll getPayrollById(Long id) {
        return payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found with id " + id));
    }


    public Payroll addPayroll(PayrollDto dto) {
        Employee emp = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Employee not found with id " + dto.getEmployeeId()));

        Payroll payroll = payrollMapper.toEntity(dto);
        payroll.setEmployee(emp);

        return payrollRepository.save(payroll);
    }

    public Payroll updatePayroll(Long id, PayrollDto dto) {
        Payroll existing = getPayrollById(id);

        // Only allow updating payroll details, not employee reassignment
        existing.setBasicSalary(dto.getBasicSalary());
        existing.setBonus(dto.getBonus());
        existing.setDeductions(dto.getDeductions());

        return payrollRepository.save(existing);
    }

    public void deletePayroll(Long id) {
        Payroll existing = getPayrollById(id); // ensure exists, otherwise 404
        payrollRepository.delete(existing);
    }
}
