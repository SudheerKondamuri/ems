package com.cluster.ems.service;

import com.cluster.ems.dto.PayrollDto;
import com.cluster.ems.entity.Employee;
import com.cluster.ems.entity.Payroll;
import com.cluster.ems.mapper.PayrollMapper;
import com.cluster.ems.repository.EmployeeRepository;
import com.cluster.ems.repository.PayrollRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PayrollService {

    @Autowired
    private PayrollRepository payrollRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PayrollMapper payrollMapper;

    /**
     * ✅ Create a new payroll entry
     */
    public PayrollDto createPayroll(PayrollDto dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + dto.getEmployeeId()));

        Payroll payroll = payrollMapper.toEntity(dto, employee);

        // Ensure checkDate is set if not provided
        if (payroll.getCheckDate() == null) {
            payroll.setCheckDate(LocalDate.now());
        }

        Payroll saved = payrollRepository.save(payroll);
        return payrollMapper.toDTO(saved);
    }
    public List<PayrollDto> getAllPayrolls() {
        return payrollRepository.findAll()
                .stream()
                .map(payrollMapper::toDTO)
                .collect(Collectors.toList());
    }
    /**
     * ✅ Get all payrolls
     */
    public Page<PayrollDto> getAllPayrolls(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        return payrollRepository.findAll(pageable)
                .map(payrollMapper::toDTO);
    }


    /**
     * ✅ Get a specific payroll by ID (checkId)
     */
    public PayrollDto getPayrollById(Long id) {
        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found with id " + id));
        return payrollMapper.toDTO(payroll);
    }

    /**
     * ✅ Update an existing payroll record
     */
    public PayrollDto updatePayroll(Long id, PayrollDto dto) {
        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found with id " + id));

        // Update payroll fields
        payroll.setBasicSalary(dto.getBasicSalary());
        payroll.setBonus(dto.getBonus());
        payroll.setDeductions(dto.getDeductions());
        payroll.calculateNetPay();

        // Optional: update checkDate if you want to mark "updated today"
        payroll.setCheckDate(LocalDate.now());

        Payroll updated = payrollRepository.save(payroll);
        return payrollMapper.toDTO(updated);
    }

    /**
     * ✅ Get all payrolls for a specific employee (useful for detail views)
     */
    public Page<PayrollDto> getPayrollsByEmployee(Long employeeId, int page, int size) {
        Pageable pageable = PageRequest.of(page,size, Sort.by("checkDate").descending());
        Page<Payroll> payrollPage = payrollRepository.findByEmployee_Id(employeeId,pageable);
        return payrollPage.map(payrollMapper::toDTO);
    }



    /**
     * ✅ Delete a payroll record
     */
    public void deletePayroll(Long id) {
        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found with id " + id));
        payrollRepository.delete(payroll);
    }
}
