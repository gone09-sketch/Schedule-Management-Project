package com.schedulesproject.controller;

import com.schedulesproject.dto.ScheduleCreateRequestDto;
import com.schedulesproject.dto.ScheduleCreateResponseDto;
import com.schedulesproject.service.ScheduleService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/schedules")

public class ScheduleController {

    // 속성
    private final ScheduleService scheduleService;


    // 생성자
    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }


    // 기능

    // 일정생성
    @PostMapping
    public ScheduleCreateResponseDto createScheduleAPI(@RequestBody ScheduleCreateRequestDto requestDto) {
        ScheduleCreateResponseDto createResponseAPI = scheduleService.createSchedule(requestDto);
        return createResponseAPI;
    }






}
