package com.schedulesproject.exception;

public class ScheduleNotFoundException extends RuntimeException {

    // 속
    private static final String Error_Message = "해당 일정이 존재하지 않습니다";


    // 생
    public ScheduleNotFoundException() {
        super(Error_Message);
    }

    // 기

}
