package com.david.WebService_Uppgifter_Lektion_6.controller;

import com.david.WebService_Uppgifter_Lektion_6.dto.StudentRequest;
import com.david.WebService_Uppgifter_Lektion_6.dto.StudentResponse;
import com.david.WebService_Uppgifter_Lektion_6.model.Student;
import com.david.WebService_Uppgifter_Lektion_6.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("v1/student")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/getallstudents")
    public ResponseEntity<List<StudentResponse>> getAllStudents() {

        List<Student> listOfStudents = studentService.getAllStudents();

        if (listOfStudents.isEmpty()) {

            return ResponseEntity.noContent().build();
        }

        List<StudentResponse> studentResponseList = new ArrayList<>();

        for (Student s : listOfStudents) {

            studentResponseList.add(new StudentResponse(s.getId(), s.getName(), s.isEnabled()));

        }
        return ResponseEntity.ok(studentResponseList);

    }

    @GetMapping("/getstudentbyname/{name}")
    public ResponseEntity <List<StudentResponse>> getStudentByName(@PathVariable String name) {

        List<Student> listOfStudents = studentService.getAllStudents();

        if (listOfStudents.isEmpty()) {

            return ResponseEntity.noContent().build();
        }

        List<StudentResponse> studentResponseList = new ArrayList<>();

        for (Student s : listOfStudents) {

            studentResponseList.add(new StudentResponse(s.getId(), s.getName(), s.isEnabled()));
        }
        return ResponseEntity.ok(studentResponseList);
    }



    @GetMapping("/getstudentbyid/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable long id) {
        Optional<Student> student = studentService.getStudentById(id);

        if (student.isPresent()) {
            Student s = student.get();
            StudentResponse response = new StudentResponse(s.getId(), s.getName(), s.isEnabled());
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping("/addstudent")
    public ResponseEntity<StudentResponse> addStudent(@RequestBody @Valid StudentRequest request) {

        Student student = new Student(request.name(), request.password(), request.isEnabled());
        Student savedStudent = studentService.addStudent(student);

        StudentResponse response = new StudentResponse(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.isEnabled()
        );

        return ResponseEntity.status(201).body(response);
    }


    @DeleteMapping("/deletestudentby/{id}")
    public ResponseEntity<Object> deleteStudent(@PathVariable Long id) {

        Optional<Student> student = studentService.getStudentById(id);
        boolean wasDeleted = studentService.deleteStudentById(id);

        if (wasDeleted) {
            return ResponseEntity.ok(student + " was deleted");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
