package com.schedulesproject.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Entity
@Table(name = "schedules")
/**
 * @EntityListeners = 이 Entity에 감지자(Listener)를 등록한다
 * => Entity에 특정 이벤트가 발생했을 때, 자동으로 실행할 클래스를 지정하는 어노테이션
 * AuditingEntityListener => 실제로 날짜를 자동 주입해주는 Spring 내장 클래스
 */
@EntityListeners(AuditingEntityListener.class)

public class Schedule {

    // 속성
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String title;
    private String description;
    private String name;
    private String password;

    @CreatedDate
    @Column(updatable = false) // 최초 저장 이후 수정 불가
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;


    // 생성자
    /**
     * JPA 가 활용하는 생성자
     * => JPA가 DB에서 데이터를 꺼내올 때 빈 객체를 먼저 만들고 나서 값을 채워넣기 때문에 기본 생성자(파라미터가 없는 생성자)가 반드시 필요.
     * => 외부에서 new Schedule() 로 빈 객체를 만드는 것을 막기 위해 protected
     */
    protected Schedule() {}

    /**
     * 새 일정 만들 때 사용되는 생성자
     */
    public Schedule(String title, String description, String name, String password) {
        this.title = title;
        this.description = description;
        this.name = name;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }


    // update
    public void update(String title, String name) {
        //null이 아닐 때만 변경, null인 경우 기존 데이터 유지
        if(title != null) this.title = title;
        if(name != null) this.name = name;
    }



}
