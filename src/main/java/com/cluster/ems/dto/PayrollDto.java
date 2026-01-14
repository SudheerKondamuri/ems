package com.cluster.ems.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PayrollDto {
    private Long checkId;
    private Long employeeId;
    private Double basicSalary;
    private Double bonus;
    private Double deductions;
    private Double netPay;
    private LocalDate checkDate;


}
