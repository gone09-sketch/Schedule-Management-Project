package com.schedulesproject.dto;

public class SchedulePatchRequestDto {

    // title과 name만 수정 가능
    // 요청할 때 password 전달

    // 속성
    private String title;
    private String name;
    private String password;


    // 생성자
    // 기본 생성자 - 파라미터(매개변수)X
    public SchedulePatchRequestDto() {}



    // 기능
    // Getter
    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

}
