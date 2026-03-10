package com.tp.tp0_inf463.repository;

import com.tp.tp0_inf463.entities.Grade;
import com.tp.tp0_inf463.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudent(Student student);
}
