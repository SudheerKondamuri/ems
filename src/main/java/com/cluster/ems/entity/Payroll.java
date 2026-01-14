package com.cluster.ems.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "check_id")
    private Long checkId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private Double basicSalary;
    private Double bonus;
    private Double deductions;
    private Double netPay;

    @Column(name = "check_date")
    private LocalDate checkDate = LocalDate.now(); // automatically set when created

    @PrePersist
    @PreUpdate
    public void calculateNetPay() {
        this.netPay = (basicSalary + (bonus != null ? bonus : 0)) - (deductions != null ? deductions : 0);
    }

}
