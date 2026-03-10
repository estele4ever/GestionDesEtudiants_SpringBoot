package com.tp.tp0_inf463.services;

import com.tp.tp0_inf463.entities.Grade;
import com.tp.tp0_inf463.entities.Student;
import com.tp.tp0_inf463.repository.GradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public Grade addGrade(Grade grade) {
        return gradeRepository.save(grade);
    }

    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    public List<Grade> getGradesByStudent(Student student) {
        return gradeRepository.findByStudent(student);
    }

    public Double calculateAverage(Student student) {
        if (student == null)
            return 0.0;
        List<Grade> grades = getGradesByStudent(student);
        if (grades == null || grades.isEmpty()) {
            return 0.0;
        }
        double totalWeightedGrades = 0;
        int totalCoefficients = 0;
        for (Grade grade : grades) {
            if (grade != null && grade.getCourse() != null && grade.getValue() != null) {
                int coeff = (grade.getCourse().getCoefficient() != null) ? grade.getCourse().getCoefficient() : 1;
                totalWeightedGrades += grade.getValue() * coeff;
                totalCoefficients += coeff;
            }
        }
        return totalCoefficients == 0 ? 0.0 : totalWeightedGrades / totalCoefficients;
    }

    public Map<Student, Double> getAllAverages(List<Student> students) {
        Map<Student, Double> averages = new HashMap<>();
        for (Student student : students) {
            averages.put(student, calculateAverage(student));
        }
        return averages;
    }

    public Student getBestStudent(List<Student> students) {
        if (students.isEmpty())
            return null;
        return students.stream()
                .max((s1, s2) -> calculateAverage(s1).compareTo(calculateAverage(s2)))
                .orElse(null);
    }

    public Student getWorstStudent(List<Student> students) {
        if (students.isEmpty())
            return null;
        return students.stream()
                .min((s1, s2) -> calculateAverage(s1).compareTo(calculateAverage(s2)))
                .orElse(null);
    }

    public List<Student> getSuccessfulStudents(List<Student> students) {
        return students.stream()
                .filter(s -> calculateAverage(s) >= 10.0)
                .collect(Collectors.toList());
    }
}
