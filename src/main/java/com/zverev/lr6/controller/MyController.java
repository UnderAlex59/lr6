package com.zverev.lr6.controller;

import com.zverev.lr6.entity.Discipline;
import com.zverev.lr6.entity.Student;
import com.zverev.lr6.service.DisciplineService;
import com.zverev.lr6.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MyController {
    @Autowired
    StudentService studentService;

    @Autowired
    DisciplineService disciplineService;

    @GetMapping("/students")
    public ResponseEntity<List<Student>> allStudents() {
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable("id") int id) {
        Student student = studentService.getStudent(id);
        if (student == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @PostMapping("/students")
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        if (student == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        if (student.getAge() < 15) {
            return new ResponseEntity<>(HttpStatus.TOO_EARLY);
        }
        return new ResponseEntity<>(studentService.saveStudent(student), HttpStatus.CREATED);
    }

    @PutMapping("/students")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student) {
        return new ResponseEntity<>(studentService.saveStudent(student), HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable("id") int id) {
        studentService.deleteStudent(id);
        return new ResponseEntity<>(String.format("Пользователь с id = %s удален", id),  HttpStatus.OK);
    }

    @GetMapping("/disciplines")
    public ResponseEntity<List<Discipline>> allDisciplines() {
        return new ResponseEntity<>(disciplineService.getAllDisciplines(), HttpStatus.OK);
    }

    @GetMapping("/disciplines/{id}")
    public ResponseEntity<Discipline> getDiscipline(@PathVariable("id") int id) {
        Discipline discipline = disciplineService.getDiscipline(id);
        if (discipline == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(discipline, HttpStatus.OK);
    }

    @PostMapping("/disciplines")
    public ResponseEntity<Discipline> saveDiscipline(@RequestBody Discipline discipline) {
        if (discipline == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        if (discipline.getTeacher() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(disciplineService.saveDiscipline(discipline), HttpStatus.CREATED);
    }

    @PutMapping("/disciplines")
    public ResponseEntity<Discipline> updateDiscipline(@RequestBody Discipline discipline) {
        return new ResponseEntity<>(disciplineService.saveDiscipline(discipline), HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/disciplines/{id}")
    public ResponseEntity<String> deleteDiscipline(@PathVariable("id") int id) {
        disciplineService.deleteDiscipline(id);
        return new ResponseEntity<>(String.format("Учебная дисциплина с id = %s удалена", id),  HttpStatus.OK);
    }
}
