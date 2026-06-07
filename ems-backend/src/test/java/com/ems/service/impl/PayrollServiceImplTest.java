package com.ems.service.impl;

import com.ems.entity.Payroll;
import com.ems.repository.PayrollRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
class PayrollServiceImplTest {

    @Mock
    private PayrollRepository payrollRepository;

    @InjectMocks
    private PayrollServiceImpl payrollService;

    @Test
    void serviceLoadTest() {

        Payroll payroll = Payroll.builder()
                .id(1L)
                .basicSalary(50000.0)
                .build();

        assertNotNull(payroll);
    }
}