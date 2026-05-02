package com.stt.studenttesttask.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Entity
@Setter
@Getter
@EqualsAndHashCode
@ToString
@Table(name = "student_groups")
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String nameFaculty;
    @OneToMany(mappedBy = "group")
    private List<Student> students;

    public Group(Long id, String name, String nameFaculty) {
        this.id = id;
        this.name = name;
        this.nameFaculty = nameFaculty;
    }

    public Group() {
    }
}
