package com.ems.service;

import com.ems.dto.request.PayrollRequest;
import com.ems.dto.response.PayrollResponse;

import java.util.List;

public interface PayrollService {

    PayrollResponse generatePayroll(
            PayrollRequest request);

    PayrollResponse getPayrollById(
            Long id);

    List<PayrollResponse> getAllPayrolls();
}