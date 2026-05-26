package com.lms.leave_management_system.controller;

import com.lms.leave_management_system.dto.LeaveRequestDto;
import com.lms.leave_management_system.entity.LeaveRequest;
import com.lms.leave_management_system.service.LeaveRequestService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave-requests")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    public LeaveRequestController(
            LeaveRequestService leaveRequestService) {

        this.leaveRequestService = leaveRequestService;
    }

    @PostMapping
    @PreAuthorize("hasRole('EMPLOYEE')")
    public LeaveRequest createLeaveRequest(
            @RequestBody LeaveRequestDto dto) {

        return leaveRequestService.createLeaveRequest(dto);
    }

    @GetMapping
    public List<LeaveRequest> getAllLeaveRequests() {

        return leaveRequestService.getAllLeaveRequests();
    }

    @GetMapping("/user/{userId}")
    public List<LeaveRequest> getLeavesByUserId(
            @PathVariable Long userId) {

        return leaveRequestService.getLeavesByUserId(userId);
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('MANAGER')")
    public LeaveRequest approveLeave(
            @PathVariable Long id) {

        return leaveRequestService.approveLeave(id);
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('MANAGER')")
    public LeaveRequest rejectLeave(
            @PathVariable Long id) {

        return leaveRequestService.rejectLeave(id);
    }
    @DeleteMapping("/{id}")
    public String deleteLeaveRequest(
            @PathVariable Long id) {

        leaveRequestService.deleteLeaveRequest(id);

        return "Leave Request Deleted Successfully";
    }
}