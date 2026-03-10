package com.tp.tp0_inf463.controller;

import com.tp.tp0_inf463.entities.Grade;
import com.tp.tp0_inf463.entities.Student;
import com.tp.tp0_inf463.entities.Course;
import com.tp.tp0_inf463.services.GradeService;
import com.tp.tp0_inf463.services.StudentService;
import com.tp.tp0_inf463.services.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/grades")
public class GradeController {

    private final GradeService gradeService;
    private final StudentService studentService;
    private final CourseService courseService;

    public GradeController(GradeService gradeService, StudentService studentService, CourseService courseService) {
        this.gradeService = gradeService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public String listGrades(Model model) {
        model.addAttribute("grades", gradeService.getAllGrades());
        return "grades";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("grade", new Grade());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("courses", courseService.getAllCourses());
        return "add-grade";
    }

    @PostMapping("/add")
    public String addGrade(@ModelAttribute Grade grade) {
        gradeService.addGrade(grade);
        return "redirect:/grades";
    }
}
