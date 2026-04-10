package com.schedulesproject;

import jakarta.persistence.EntityListeners;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing // 엔티티가 생성되거나 수정될 때 자동으로 날짜/시간을 저장해주는 기능
@SpringBootApplication
public class SchedulesProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SchedulesProjectApplication.class, args);
    }

}
