package com.ems.service.impl;

import com.ems.dto.request.LeaveRequest;
import com.ems.dto.response.LeaveResponse;
import com.ems.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    @Override
    public LeaveResponse applyLeave(
            LeaveRequest request) {
        return null;
    }

    @Override
    public LeaveResponse approveLeave(
            Long leaveId) {
        return null;
    }

    @Override
    public LeaveResponse rejectLeave(
            Long leaveId) {
        return null;
    }

    @Override
    public List<LeaveResponse> getAllLeaves() {
        return List.of();
    }
}