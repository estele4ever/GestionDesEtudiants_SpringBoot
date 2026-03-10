package com.tp.tp0_inf463.controller;

import com.tp.tp0_inf463.entities.Student;
import com.tp.tp0_inf463.services.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller()
@RequestMapping("/students")
public class StudentController {

    public final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping()
    public String ListStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }

    @GetMapping("/add")
    public String AddStudent(ModelMap map) {
        map.addAttribute("student", new Student());
        return "add-student";
    }

    @PostMapping("/add")
    public String SaveStudente(@ModelAttribute Student student) {
        studentService.createStudent(student);
        return "redirect:/students";
    }

}
