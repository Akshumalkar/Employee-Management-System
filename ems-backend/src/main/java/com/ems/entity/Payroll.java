package com.ems.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "payrolls")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double basicSalary;

    private Double allowances;

    private Double deductions;

    private Double netSalary;

    private LocalDate payrollDate;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
}