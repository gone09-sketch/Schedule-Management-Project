package com.schedulesproject.exception;

public class InvalidPasswordException extends RuntimeException {

    // 속
    private static final String Error_MESSAGE = "비밀번호가 일치하지 않습니다.";

    // 생
    public InvalidPasswordException() {
        super(Error_MESSAGE);
    }

    // 기
}
