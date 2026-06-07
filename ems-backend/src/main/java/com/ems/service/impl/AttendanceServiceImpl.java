package com.ems.service.impl;

import com.ems.entity.Attendance;
import com.ems.entity.Employee;

import java.time.LocalDate;
import java.time.LocalDateTime;
import com.ems.dto.request.AttendanceRequest;
import com.ems.dto.response.AttendanceResponse;
import com.ems.repository.AttendanceRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl
        implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public AttendanceResponse checkIn(
            AttendanceRequest request) {

        Employee employee =
                employeeRepository.findById(
                                request.getEmployeeId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found"));

        LocalDate today = LocalDate.now();

        attendanceRepository
                .findByEmployeeIdAndAttendanceDate(
                        employee.getId(),
                        today)
                .ifPresent(attendance -> {
                    throw new RuntimeException(
                            "Employee already checked in today");
                });

        Attendance attendance =
                Attendance.builder()
                        .employee(employee)
                        .attendanceDate(today)
                        .checkInTime(LocalDateTime.now())
                        .build();

        Attendance savedAttendance =
                attendanceRepository.save(attendance);

        return AttendanceResponse.builder()
                .id(savedAttendance.getId())
                .employeeName(
                        employee.getFirstName()
                                + " "
                                + employee.getLastName())
                .attendanceDate(
                        savedAttendance.getAttendanceDate())
                .checkInTime(
                        savedAttendance.getCheckInTime())
                .checkOutTime(
                        savedAttendance.getCheckOutTime())
                .build();
    }

    @Override
    public AttendanceResponse checkOut(
            AttendanceRequest request) {

        LocalDate today = LocalDate.now();

        Attendance attendance =
                attendanceRepository
                        .findByEmployeeIdAndAttendanceDate(
                                request.getEmployeeId(),
                                today)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Check-in not found"));

        attendance.setCheckOutTime(
                LocalDateTime.now());

        Attendance updatedAttendance =
                attendanceRepository.save(
                        attendance);

        return AttendanceResponse.builder()
                .id(updatedAttendance.getId())
                .employeeName(
                        updatedAttendance
                                .getEmployee()
                                .getFirstName()
                                + " "
                                + updatedAttendance
                                .getEmployee()
                                .getLastName())
                .attendanceDate(
                        updatedAttendance.getAttendanceDate())
                .checkInTime(
                        updatedAttendance.getCheckInTime())
                .checkOutTime(
                        updatedAttendance.getCheckOutTime())
                .build();
    }
}