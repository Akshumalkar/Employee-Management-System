package com.ems.service.impl;

import com.ems.dto.request.EmployeeRequest;
import com.ems.dto.response.EmployeeResponse;
import com.ems.entity.Department;
import com.ems.entity.Employee;
import com.ems.repository.DepartmentRepository;
import com.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void createEmployeeTest() {

        Department department = Department.builder()
                .id(1L)
                .name("IT")
                .build();

        EmployeeRequest request = EmployeeRequest.builder()
                .firstName("Akshay")
                .lastName("Malkar")
                .email("akshay@gmail.com")
                .phoneNumber("9876543210")
                .designation("Developer")
                .salary(50000.0)
                .departmentId(1L)
                .build();

        Employee employee = Employee.builder()
                .firstName("Akshay")
                .lastName("Malkar")
                .email("akshay@gmail.com")
                .department(department)
                .build();

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        EmployeeResponse response =
                employeeService.createEmployee(request);

        assertNotNull(response);

        verify(employeeRepository, times(1))
                .save(any(Employee.class));
    }
}