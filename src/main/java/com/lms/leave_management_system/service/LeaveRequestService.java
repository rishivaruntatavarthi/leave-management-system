package com.lms.leave_management_system.service;

import com.lms.leave_management_system.dto.LeaveRequestDto;
import com.lms.leave_management_system.entity.LeaveRequest;
import com.lms.leave_management_system.entity.LeaveStatus;
import com.lms.leave_management_system.entity.User;
import com.lms.leave_management_system.exception.LeaveRequestNotFoundException;
import com.lms.leave_management_system.exception.UserNotFoundException;
import com.lms.leave_management_system.repository.LeaveRequestRepository;
import com.lms.leave_management_system.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final UserRepository userRepository;

    public LeaveRequestService(
            LeaveRequestRepository leaveRequestRepository,
            UserRepository userRepository) {

        this.leaveRequestRepository = leaveRequestRepository;
        this.userRepository = userRepository;
    }

    public LeaveRequest createLeaveRequest(
            LeaveRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: "
                                        + dto.getUserId()));

        LeaveRequest leaveRequest = new LeaveRequest();

        leaveRequest.setReason(dto.getReason());
        leaveRequest.setStatus(LeaveStatus.PENDING);
        leaveRequest.setUser(user);

        return leaveRequestRepository.save(leaveRequest);
    }

    public List<LeaveRequest> getAllLeaveRequests() {

        return leaveRequestRepository.findAll();
    }

    public List<LeaveRequest> getLeavesByUserId(
            Long userId) {

        return leaveRequestRepository.findByUserId(userId);
    }
    public void deleteLeaveRequest(Long id) {

        leaveRequestRepository.findById(id)
                .orElseThrow(() ->
                        new LeaveRequestNotFoundException(
                                "Leave request not found with id: " + id));

        leaveRequestRepository.deleteById(id);
    }

    public LeaveRequest approveLeave(Long id) {

        LeaveRequest leaveRequest =
                leaveRequestRepository.findById(id)
                        .orElseThrow(() ->
                                new LeaveRequestNotFoundException(
                                        "Leave request not found with id: "
                                                + id));

        leaveRequest.setStatus(LeaveStatus.APPROVED);

        return leaveRequestRepository.save(leaveRequest);
    }

    public LeaveRequest rejectLeave(Long id) {

        LeaveRequest leaveRequest =
                leaveRequestRepository.findById(id)
                        .orElseThrow(() ->
                                new LeaveRequestNotFoundException(
                                        "Leave request not found with id: "
                                                + id));

        leaveRequest.setStatus(LeaveStatus.REJECTED);

        return leaveRequestRepository.save(leaveRequest);
    }
}