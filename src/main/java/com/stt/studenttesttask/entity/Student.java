package com.stt.studenttesttask.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.Date;

@Entity
@Setter
@Getter
@EqualsAndHashCode
@ToString
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String surName;
    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    public Student(Long id, String firstName, String lastName, String surName, Group numberGroup) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.surName = surName;
        this.group = numberGroup;
    }

    public Student() {
    }
}
