package com.schedulesproject.service;

import com.schedulesproject.dto.ScheduleCreateRequestDto;
import com.schedulesproject.dto.ScheduleCreateResponseDto;
import com.schedulesproject.entity.Schedule;
import com.schedulesproject.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service

public class ScheduleService {

    // 속성
    private final ScheduleRepository scheduleRepository;


    // 생성자
    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }


    // 기능

    // 받아온 데이터 저장
    @Transactional
    public ScheduleCreateResponseDto createSchedule(ScheduleCreateRequestDto requestDto){
        // 객체 생성 - entity
        /**
         * DB에 저장할 수 있는 건 entity만 가능하기 때문에 객체를 생성해줘야 한다.
         */
        Schedule newSchedule = new Schedule(
                requestDto.getTitle(),
                requestDto.getDescription(),
                requestDto.getName(),
                requestDto.getPassword()
        );

        // 저장 -> repository
        /**
         * newSchedule -> 아직 저장되지 않은 데이터
         * savedSchedule -> 저장이 되어 id와 createdAt, updatedAt 이 생성이 된 데이터
         */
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
}
