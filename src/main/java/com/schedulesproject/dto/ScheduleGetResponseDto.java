package com.schedulesproject.dto;

import java.time.LocalDateTime;

public class ScheduleGetResponseDto {

    // 속성
    private final Long id;
    private final String title;
    private final String description;
    private final String name;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;



    // 생성자
    public ScheduleGetResponseDto(Long id, String title, String description, String name, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.name = name;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }


    // 기능
    // Getter
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
