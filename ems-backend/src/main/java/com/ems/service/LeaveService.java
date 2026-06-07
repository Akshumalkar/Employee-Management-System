package com.ems.service;

import com.ems.dto.request.LeaveRequest;
import com.ems.dto.response.LeaveResponse;

import java.util.List;

public interface LeaveService {

    LeaveResponse applyLeave(
            LeaveRequest request);

    LeaveResponse approveLeave(
            Long leaveId);

    LeaveResponse rejectLeave(
            Long leaveId);

    List<LeaveResponse> getAllLeaves();
}