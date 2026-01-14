package com.cluster.ems.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee",
        indexes = {
        @Index(name = "idx_employee_email" , columnList = "email ")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;
}
