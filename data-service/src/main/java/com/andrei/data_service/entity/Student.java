package com.andrei.data_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter  // <-- Эта аннотация генерирует getId(), getName(), getPassport()
@Setter  // <-- Эта аннотация генерирует setId(), setName(), setPassport()
@Entity
@Table(name = "student", schema = "utmn")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "fio")
    private String name;

    @Column(name = "passport")
    private String passport;
}