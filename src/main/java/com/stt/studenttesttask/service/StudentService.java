package com.stt.studenttesttask.service;

import com.stt.studenttesttask.entity.Group;
import com.stt.studenttesttask.entity.Student;
import com.stt.studenttesttask.repository.GroupRepository;
import com.stt.studenttesttask.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;

    public StudentService(StudentRepository studentRepository, GroupRepository groupRepository) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
    }

    public Long createStudent(String fN, String lN, String sN, Long numGroup){
        Group group = groupRepository.findById(numGroup).orElseThrow();
        Student student = new Student();
        student.setFirstName(fN);
        student.setLastName(lN);
        student.setSurName(sN);
        student.setGroup(group);
        return studentRepository.save(student).getId();
    }
    public void deleteStudentById(Long id){
        studentRepository.deleteById(id);
    }
    public Long updateStudentById(Long id, String fN, String lN, String sN, Long numGroup){
        Group group = groupRepository.findById(numGroup).orElseThrow();
        Student student = studentRepository.findById(id).orElseThrow();
        student.setFirstName(fN);
        student.setLastName(lN);
        student.setSurName(sN);
        student.setGroup(group);
        return studentRepository.save(student).getId();
    }
    public List<Student> getAllStudent(){
        return studentRepository.findAllWithGroup();
    }
//    public List<Student >geStudentByNumberGroupIdAndLastName(Long groupId, String lastName){
//        return studentRepository.findByNumberGroup_IdAndLastName(groupId,lastName);
//    }
    public Student findeById(Long id){
        return studentRepository.getReferenceById(id);
    }
}
