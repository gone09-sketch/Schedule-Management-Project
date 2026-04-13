package com.schedulesproject.controller;

import com.schedulesproject.dto.ScheduleCreateRequestDto;
import com.schedulesproject.dto.ScheduleCreateResponseDto;
import com.schedulesproject.dto.ScheduleGetResponseDto;
import com.schedulesproject.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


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

    // 전체 일정조회
    @GetMapping
    public List<ScheduleGetResponseDto> getAllSchedules(@RequestParam(required = false) String name) {
        List<ScheduleGetResponseDto> getAllResponseAPI = scheduleService.getAllSchedule(name);
        return getAllResponseAPI;
    }

    // 선택 일정조회
    @GetMapping("/{id}")
    public ScheduleGetResponseDto getOneScheduleAPI(@PathVariable Long id) {
        ScheduleGetResponseDto getOneResponseAPI = scheduleService.getOneSchedule(id);
        return getOneResponseAPI;
    }







}
