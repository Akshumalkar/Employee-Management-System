package com.ems.controller;

import com.ems.dto.request.LeaveRequest;
import com.ems.dto.response.LeaveResponse;
import com.ems.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping
    public LeaveResponse applyLeave(
            @RequestBody LeaveRequest request) {

        return leaveService.applyLeave(request);
    }

    @PutMapping("/{id}/approve")
    public LeaveResponse approveLeave(
            @PathVariable Long id) {

        return leaveService.approveLeave(id);
    }

    @PutMapping("/{id}/reject")
    public LeaveResponse rejectLeave(
            @PathVariable Long id) {

        return leaveService.rejectLeave(id);
    }

    @GetMapping
    public List<LeaveResponse> getAllLeaves() {

        return leaveService.getAllLeaves();
    }
}