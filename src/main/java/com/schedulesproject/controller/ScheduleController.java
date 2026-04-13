package com.schedulesproject.controller;

import com.schedulesproject.dto.*;
import com.schedulesproject.exception.InvalidPasswordException;
import com.schedulesproject.exception.ScheduleNotFoundException;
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
    /** ResponseEntity<>
     * 응답을 내보낼 때 조작(바디나 헤더)할 때 미리 기능으로 만들어져 있지 않다면 피곤해짐!
     * 응답 구조를 잘 다룰 수 있게 미리 객체로 만들어 놓은 것이 ResponseEntity => 응답 구조를 꼼꼼하게 볼 수 있는 객체
     */

    // 일정생성
    @PostMapping
    public ResponseEntity<ScheduleCreateResponseDto> createScheduleAPI(@RequestBody ScheduleCreateRequestDto createRequestDto) {
        ScheduleCreateResponseDto createResponseAPI = scheduleService.createSchedule(createRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createResponseAPI);
    }

    // 전체 일정조회
    @GetMapping
    public ResponseEntity<List<ScheduleGetResponseDto>> getAllSchedules(@RequestParam(required = false) String name) {
        List<ScheduleGetResponseDto> getAllResponseAPI = scheduleService.getAllSchedule(name);
        return ResponseEntity.status(HttpStatus.OK).body(getAllResponseAPI);
    }

    // 선택 일정조회
    @GetMapping("/{id}")
    public ResponseEntity<ScheduleGetResponseDto> getOneScheduleAPI(@PathVariable("id")Long scheduleId) {

        try {
            // 예외가 발생하는 코드
            ScheduleGetResponseDto getOneResponseAPI = scheduleService.getOneSchedule(scheduleId);
            return ResponseEntity.status(HttpStatus.OK).body(getOneResponseAPI);

        } catch (ScheduleNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // 일정수정
    @PatchMapping("/{id}")
    public ResponseEntity<SchedulePatchResponseDto> patchScheduleAPI(@PathVariable("id") Long scheduleId, @RequestBody SchedulePatchRequestDto patchRequestDto) {

        /* try-catch 예외 사용 문제점
         * 예외 메세지를 보여줄 수 없다(호출한 쪽에서 읽을 수 없다). (상태코드만 알 수 있음)
         */

        try {
            // 예외가 발생하는 코드
            SchedulePatchResponseDto patchScheduleAPI = scheduleService.patchSchedule(scheduleId, patchRequestDto);
            return ResponseEntity.status(HttpStatus.OK).body(patchScheduleAPI);

        } catch (ScheduleNotFoundException e) {
            // 예외처리
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 상태코드만 보낼 수 있음
        } catch (InvalidPasswordException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }


    // 일정삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScheduleAPI(@PathVariable("id") Long scheduleId, @RequestBody ScheduleDeleteRequestDto deleteRequestDto) {

        try {
            // 예외가 발생하는 코드
            scheduleService.deleteSchedule(scheduleId, deleteRequestDto);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

        } catch (ScheduleNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        } catch (InvalidPasswordException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }







}
