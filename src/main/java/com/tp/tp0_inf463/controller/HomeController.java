package com.tp.tp0_inf463.controller;

import com.tp.tp0_inf463.entities.Student;
import com.tp.tp0_inf463.services.GradeService;
import com.tp.tp0_inf463.services.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final StudentService studentService;
    private final GradeService gradeService;

    public HomeController(StudentService studentService, GradeService gradeService) {
        this.studentService = studentService;
        this.gradeService = gradeService;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Student> allStudents = studentService.getAllStudents();
        
        model.addAttribute("bestStudent", gradeService.getBestStudent(allStudents));
        model.addAttribute("worstStudent", gradeService.getWorstStudent(allStudents));
        model.addAttribute("successfulStudents", gradeService.getSuccessfulStudents(allStudents));
        model.addAttribute("averages", gradeService.getAllAverages(allStudents));
        
        return "index";
    }
}
