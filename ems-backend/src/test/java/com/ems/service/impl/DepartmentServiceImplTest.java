package com.ems.service.impl;

import com.ems.dto.request.DepartmentRequest;
import com.ems.dto.response.DepartmentResponse;
import com.ems.entity.Department;
import com.ems.repository.DepartmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceImplTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentServiceImpl departmentService;

    @Test
    void createDepartmentTest() {

        DepartmentRequest request = DepartmentRequest.builder()
                .name("IT")
                .code("IT001")
                .description("Information Technology")
                .build();

        Department department = Department.builder()
                .id(1L)
                .name("IT")
                .code("IT001")
                .description("Information Technology")
                .build();

        when(departmentRepository.save(any(Department.class)))
                .thenReturn(department);

        DepartmentResponse response =
                departmentService.createDepartment(request);

        assertNotNull(response);
        assertEquals("IT", response.getName());
    }
}