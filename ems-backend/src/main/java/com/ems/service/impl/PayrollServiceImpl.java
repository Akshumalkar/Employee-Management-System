package com.ems.service.impl;

import com.ems.dto.request.PayrollRequest;
import com.ems.dto.response.PayrollResponse;
import com.ems.entity.Employee;
import com.ems.entity.Payroll;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.PayrollRepository;
import com.ems.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollServiceImpl implements PayrollService {

    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public PayrollResponse generatePayroll(
            PayrollRequest request) {

        Employee employee =
                employeeRepository.findById(
                                request.getEmployeeId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found"));

        Double netSalary =
                request.getBasicSalary()
                        + request.getAllowances()
                        - request.getDeductions();

        Payroll payroll = Payroll.builder()
                .employee(employee)
                .basicSalary(request.getBasicSalary())
                .allowances(request.getAllowances())
                .deductions(request.getDeductions())
                .netSalary(netSalary)
                .payrollDate(LocalDate.now())
                .build();

        Payroll savedPayroll =
                payrollRepository.save(payroll);

        return PayrollResponse.builder()
                .id(savedPayroll.getId())
                .employeeName(
                        employee.getFirstName()
                                + " "
                                + employee.getLastName())
                .basicSalary(savedPayroll.getBasicSalary())
                .allowances(savedPayroll.getAllowances())
                .deductions(savedPayroll.getDeductions())
                .netSalary(savedPayroll.getNetSalary())
                .payrollDate(savedPayroll.getPayrollDate())
                .build();
    }

    @Override
    public PayrollResponse getPayrollById(
            Long id) {

        Payroll payroll =
                payrollRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Payroll not found"));

        return PayrollResponse.builder()
                .id(payroll.getId())
                .employeeName(
                        payroll.getEmployee().getFirstName()
                                + " "
                                + payroll.getEmployee().getLastName())
                .basicSalary(payroll.getBasicSalary())
                .allowances(payroll.getAllowances())
                .deductions(payroll.getDeductions())
                .netSalary(payroll.getNetSalary())
                .payrollDate(payroll.getPayrollDate())
                .build();
    }

    @Override
    public List<PayrollResponse> getAllPayrolls() {

        return payrollRepository.findAll()
                .stream()
                .map(payroll ->
                        PayrollResponse.builder()
                                .id(payroll.getId())
                                .employeeName(
                                        payroll.getEmployee().getFirstName()
                                                + " "
                                                + payroll.getEmployee().getLastName())
                                .basicSalary(payroll.getBasicSalary())
                                .allowances(payroll.getAllowances())
                                .deductions(payroll.getDeductions())
                                .netSalary(payroll.getNetSalary())
                                .payrollDate(payroll.getPayrollDate())
                                .build())
                .toList();
    }
}