package com.schedulesproject.dto;

public class ScheduleCreateRequestDto {

    // 속성
    private String title;
    private String description;
    private String name;
    private String password;


    // 생성자
    // 기본 생성자 - 파라미터(매개변수)X
    public ScheduleCreateRequestDto() {}


    // 기능

    // Getter
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

}
