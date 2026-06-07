package com.ems.service;

import com.ems.dto.request.AttendanceRequest;
import com.ems.dto.response.AttendanceResponse;

public interface AttendanceService {

    AttendanceResponse checkIn(
            AttendanceRequest request
    );

    AttendanceResponse checkOut(
            AttendanceRequest request
    );
}