package com.ems.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayrollRequest {

    private Long employeeId;

    private Double basicSalary;

    private Double allowances;

    private Double deductions;
}