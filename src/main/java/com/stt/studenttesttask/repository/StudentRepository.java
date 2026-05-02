package com.stt.studenttesttask.repository;

import com.stt.studenttesttask.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    //List<Student> findByNumberGroup_IdAndLastName(Long groupId, String lastName);
    @Query("SELECT s FROM Student s JOIN FETCH s.group")
    List<Student> findAllWithGroup();
}
