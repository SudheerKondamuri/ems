package com.cluster.ems.controller;

import com.cluster.ems.dto.PayrollDto;
import com.cluster.ems.entity.Payroll;
import com.cluster.ems.mapper.PayrollMapper;
import com.cluster.ems.service.PayrollService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payrolls")
@CrossOrigin(origins = "http://localhost:3000") // allow React
public class PayrollController {

    private final PayrollService payrollService;
    private final PayrollMapper payrollMapper;

    public PayrollController(PayrollService payrollService, PayrollMapper payrollMapper) {
        this.payrollService = payrollService;
        this.payrollMapper = payrollMapper;
    }

    // ADD PAYROLL
    @PostMapping
    public ResponseEntity<PayrollDto> addPayroll(@RequestBody PayrollDto dto) {
        Payroll savedPayroll = payrollService.addPayroll(dto);
        PayrollDto responseDto = payrollMapper.toDto(savedPayroll);
        return ResponseEntity.ok(responseDto);
    }

    // GET ALL PAYROLLS
    @GetMapping
    public ResponseEntity<List<PayrollDto>> getAllPayrolls() {
        List<Payroll> payrolls = payrollService.getAllPayrolls(); // service method
        List<PayrollDto> dtos = payrolls.stream()
                .map(payrollMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PayrollDto> getPayrollById(@PathVariable Long id) {
        Payroll payroll = payrollService.getPayrollById(id);
        return ResponseEntity.ok(payrollMapper.toDto(payroll));
    }


    // (optional) UPDATE PAYROLL
    @PutMapping("/{id}")
    public ResponseEntity<PayrollDto> updatePayroll(@PathVariable Long id, @RequestBody PayrollDto dto) {
        Payroll updated = payrollService.updatePayroll(id, dto);
        return ResponseEntity.ok(payrollMapper.toDto(updated));
    }

    // (optional) DELETE PAYROLL
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayroll(@PathVariable Long id) {
        payrollService.deletePayroll(id);
        return ResponseEntity.noContent().build();
    }
}
