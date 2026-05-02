package com.stt.studenttesttask.controller;

import com.stt.studenttesttask.service.GroupService;
import com.stt.studenttesttask.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {
    private final GroupService groupService;
    private final StudentService studentService;

    @PostMapping("/create")
    public String createStudent(@RequestParam String fName,
                                @RequestParam String lName,
                                @RequestParam String sName,
                                @RequestParam Long numGroup){
        studentService.createStudent(fName,lName,sName,numGroup);
        return "redirect:/student/all";
    }
    @GetMapping("/create-page")
    public String showCreatePage(Model model) {
        model.addAttribute("groups", groupService.getAllGroup());
        return "create-student";
    }
    @GetMapping("/all")
    public String getAllStudents(Model model){
        model.addAttribute("students", studentService.getAllStudent());
        return "all-students";
    }
    @PostMapping("/update")
    public String updateStudent(@RequestParam Long idStudent,
                                @RequestParam String fName,
                                @RequestParam String lName,
                                @RequestParam String sName,
                                @RequestParam Long numGroup){
        studentService.updateStudentById(idStudent,fName,lName,sName,numGroup);
        return "redirect:/student/all";
    }
    @GetMapping("/edit-page")
    public String showEditPage(@RequestParam Long id, Model model) {
        model.addAttribute("student", studentService.findeById(id));
        model.addAttribute("groups", groupService.getAllGroup());
        return "edit-student";
    }
    @PostMapping("/delete")
    public String deleteStudent(@RequestParam Long idStudent){
        studentService.deleteStudentById(idStudent);
        return "redirect:/student/all";
    }
//    @GetMapping("/all-filter")
//    public String showAllFilterStudent(@RequestParam Long idStudent,
//                                     @RequestParam String lName ){
//        studentService.geStudentByNumberGroupIdAndLastName(idStudent,lName);
//        return "/sorted";
//    }
}
