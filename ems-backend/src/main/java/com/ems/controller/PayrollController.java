package com.ems.controller;

import com.ems.dto.request.PayrollRequest;
import com.ems.dto.response.PayrollResponse;
import com.ems.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payrolls")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    @PostMapping
    public PayrollResponse generatePayroll(
            @RequestBody PayrollRequest request) {

        return payrollService.generatePayroll(request);
    }

    @GetMapping("/{id}")
    public PayrollResponse getPayrollById(
            @PathVariable Long id) {

        return payrollService.getPayrollById(id);
    }

    @GetMapping
    public List<PayrollResponse> getAllPayrolls() {

        return payrollService.getAllPayrolls();
    }
}