package com.schedulesproject.controller;

import com.schedulesproject.dto.*;
import com.schedulesproject.service.ScheduleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    // 일정수정
    @PatchMapping("/{id}")
    public SchedulePatchResponseDto patchScheduleAPI(@PathVariable Long id, @RequestBody SchedulePatchRequestDto patchRequestDto) {
        SchedulePatchResponseDto patchScheduleAPI = scheduleService.patchSchedule(id, patchRequestDto);
        return patchScheduleAPI;


//        ReponseEntity<> 처리 후.. => Web 기능
        // 응답을 내보낼 때 조작(바디나 헤더)할 때 미리 기능으로 만들어져 있지 않다면 피곤해짐!
        // 응답 구조를 잘 다룰 수 있게 미리 객체로 만들어 놓은 것이 ResponseEntity => 응답 구조를 꼼꼼하게 볼 수 있는 객체

//        try {
//            // 예외가 발생하는 코드
//            SchedulePatchResponseDto patchScheduleAPI = scheduleService.patchSchedule(id, patchRequestDto);
//            return ResponseEntity.status(HttpStatus.OK).body(patchScheduleAPI);
//
//            // 문제점
//            /**
//             * 1. Service에서 IllegalArgumentException가 2개 있어서 일정이 없을 때와 비밀번호가 일치하지 않을 때 모두 403
//             * 2. 예외 메세지를 보여줄 수 없다(호출한 쪽에서 읽을 수 없다). (상태코드만 알 수 있음)
//             */
//        } catch (IllegalArgumentException e) {
//            // 예외처리
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build(); // 상태코드만 보낼 수 있음
//        }
    }


    // 일정삭제
    @DeleteMapping("{id}")
    public void deleteScheduleAPI(@PathVariable Long id, @RequestBody ScheduleDeleteRequestDto deleteRequestDto) {
        scheduleService.deleteSchedule(id, deleteRequestDto);
    }







}
