package com.ems.controller;

import com.ems.dto.request.AttendanceRequest;
import com.ems.dto.response.AttendanceResponse;
import com.ems.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/check-in")
    public AttendanceResponse checkIn(
            @RequestBody AttendanceRequest request) {

        return attendanceService.checkIn(request);
    }

    @PostMapping("/check-out")
    public AttendanceResponse checkOut(
            @RequestBody AttendanceRequest request) {

        return attendanceService.checkOut(request);
    }
}