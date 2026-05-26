package com.lms.leave_management_system.exception;

public class LeaveRequestNotFoundException
        extends RuntimeException {

    public LeaveRequestNotFoundException(
            String message) {

        super(message);
    }
}