package com.ems.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class PayrollResponse {

    private Long id;

    private String employeeName;

    private Double basicSalary;

    private Double allowances;

    private Double deductions;

    private Double netSalary;

    private LocalDate payrollDate;
}