package com.schedulesproject.service;

import com.schedulesproject.dto.*;
import com.schedulesproject.entity.Schedule;
import com.schedulesproject.exception.InvalidPasswordException;
import com.schedulesproject.exception.ScheduleNotFoundException;
import com.schedulesproject.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.stream.Collectors;


@Service

public class ScheduleService {

    // 속성
    private final ScheduleRepository scheduleRepository;


    // 생성자
    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }


    // 기능

    // 일정 생성
        // 받아온 데이터 저장
    @Transactional
    public ScheduleCreateResponseDto createSchedule(ScheduleCreateRequestDto requestDto){
        // 객체 생성 - entity
        /* DB에 저장할 수 있는 건 entity만 가능하기 때문에 객체를 생성해줘야 한다.*/
        Schedule newSchedule = new Schedule(
                requestDto.getTitle(),
                requestDto.getDescription(),
                requestDto.getName(),
                requestDto.getPassword()
        );

        // 저장 -> repository
        /* newSchedule -> 아직 저장되지 않은 데이터
         * savedSchedule -> 저장이 되어 id와 createdAt, updatedAt 생성이 된 데이터 */
        Schedule savedSchedule = scheduleRepository.save(newSchedule);

        // 반환 -> controller
        ScheduleCreateResponseDto createResponse = new ScheduleCreateResponseDto(
                savedSchedule.getId(),
                savedSchedule.getTitle(),
                savedSchedule.getDescription(),
                savedSchedule.getName(),
                savedSchedule.getCreatedAt(),
                savedSchedule.getUpdatedAt()
        );
        return createResponse;
    }


    // 일정 선택 조회
    @Transactional(readOnly = true)
    public ScheduleGetResponseDto getOneSchedule(Long scheduleId) {

        // repository에서 해당 id 데이터 찾아오기
        Schedule findOneSchedule  = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ScheduleNotFoundException());

        // 반환 -> controller
        ScheduleGetResponseDto getOneResponse = new ScheduleGetResponseDto(
                findOneSchedule.getId(),
                findOneSchedule.getTitle(),
                findOneSchedule.getDescription(),
                findOneSchedule.getName(),
                findOneSchedule.getCreatedAt(),
                findOneSchedule.getUpdatedAt()
        );
        return getOneResponse;
    }


    // 일정 전체 조회
    @Transactional(readOnly = true)
    public List<ScheduleGetResponseDto> getAllSchedule(String name) {

        List<ScheduleGetResponseDto> getAllSchedule = scheduleRepository.findAll().stream()
                // name이 null 전체조회, 아니면 name필터링
                // 중간 연산 등록
                .filter(schedule -> {
                    if(name == null) return true;
                    return schedule.getName().equals(name);
                })
                .map(schedule -> new ScheduleGetResponseDto(
                        schedule.getId(),
                        schedule.getTitle(),
                        schedule.getDescription(),
                        schedule.getName(),
                        schedule.getCreatedAt(),
                        schedule.getUpdatedAt()
                ))
                // 최종 연산
                .collect(Collectors.toList());

        return getAllSchedule;
    }


    // 일정 수정
    @Transactional
    public SchedulePatchResponseDto patchSchedule(Long scheduleId, SchedulePatchRequestDto patchRequestDto) {

        // repository에서 해당 id 데이터 가져오기
        Schedule updateSchedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ScheduleNotFoundException());

        // 비밀번호 검증
        if (!updateSchedule.getPassword().equals(patchRequestDto.getPassword())) {
            throw new InvalidPasswordException();
        }

        // 수정내용 update
        updateSchedule.update(
                patchRequestDto.getTitle(),
                patchRequestDto.getName()
        );

        // 반환 -> controller
        SchedulePatchResponseDto patchResponse = new SchedulePatchResponseDto(
                updateSchedule.getId(),
                updateSchedule.getTitle(),
                updateSchedule.getDescription(),
                updateSchedule.getName(),
                updateSchedule.getCreatedAt(),
                updateSchedule.getUpdatedAt()
        );
        return patchResponse;
    }

    // 일정삭제
    @Transactional
    public void deleteSchedule(Long scheduleId, ScheduleDeleteRequestDto deleteRequestDto) {
        Schedule delete= scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ScheduleNotFoundException());

        // 비밀번호 검증
        if (!delete.getPassword().equals(deleteRequestDto.getPassword())) {
            throw new InvalidPasswordException();
        }

        // 일정 삭제 처리
        scheduleRepository.deleteById(scheduleId);

    }







}
