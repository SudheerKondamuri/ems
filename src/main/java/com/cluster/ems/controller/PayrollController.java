package com.cluster.ems.controller;

import com.cluster.ems.dto.PayrollDto;
import com.cluster.ems.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/payrolls")
public class PayrollController {

    @Autowired
    private PayrollService payrollService;

    // ✅ Create Payroll
    @PostMapping
    public ResponseEntity<PayrollDto> createPayroll(@RequestBody PayrollDto dto) {
        PayrollDto saved = payrollService.createPayroll(dto);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get All Payrolls
    @GetMapping
    public ResponseEntity<List<PayrollDto>> getAllPayrolls() {
        return ResponseEntity.ok(payrollService.getAllPayrolls());
    }
    @GetMapping("/pages")
    public ResponseEntity<String> testPagination() {
        return ResponseEntity.ok("Pagination endpoint reached successfully!");
    }

    @GetMapping("/page")
    public ResponseEntity<Page<PayrollDto>> getPayrollsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "checkDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        return ResponseEntity.ok(payrollService.getAllPayrolls(page, size, sortBy, direction));
    }
    // ✅ Get Payroll By ID (this matches frontend call)
    @GetMapping("/{id}")
    public ResponseEntity<PayrollDto> getPayrollById(@PathVariable Long id) {
        return ResponseEntity.ok(payrollService.getPayrollById(id));
    }

    // ✅ Update Payroll
    @PutMapping("/{id}")
    public ResponseEntity<PayrollDto> updatePayroll(@PathVariable Long id, @RequestBody PayrollDto dto) {
        return ResponseEntity.ok(payrollService.updatePayroll(id, dto));
    }

    // ✅ Optional: Get all payrolls for a given employee
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Page<PayrollDto>> getPayrollsByEmployee(@PathVariable Long employeeId, @RequestParam(defaultValue = "0") int page,
                                                                  @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(payrollService.getPayrollsByEmployee(employeeId, page , size));
    }



}
