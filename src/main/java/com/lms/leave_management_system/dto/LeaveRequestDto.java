package com.lms.leave_management_system.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveRequestDto {

    private String reason;

    private Long userId;
}