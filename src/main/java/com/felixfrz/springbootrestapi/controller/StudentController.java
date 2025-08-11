package com.felixfrz.springbootrestapi.controller;


import com.felixfrz.springbootrestapi.bean.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("students")
public class StudentController {

    //GET

    @GetMapping("/student")
    public ResponseEntity<Student> getStudent() {
        Student student = new Student(1, "Felix", "Frz");
        // return new ResponseEntity<>(student, HttpStatus.OK);
        return ResponseEntity.ok()
                .header("custom-header", "deji")
                .body(student);
    }


    @GetMapping
    public ResponseEntity<List<Student>> getStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Felix", "Frz"));
        students.add(new Student(2, "Felix", "Frz"));
        students.add(new Student(3, "Felix", "Frz"));
        students.add(new Student(4, "Felix", "Frz"));
        return ResponseEntity.ok(students);
    }

    @GetMapping("{id}/{firstName}/{lastName}")
    public ResponseEntity<Student> studentPathVariable(@PathVariable(name = "id", required = true) int id,
                                                       @PathVariable(name = "firstName", required = true) String firstName,
                                                       @PathVariable(name = "lastName", required = false) String lastName) {

        Student student = new Student(id, firstName, lastName);
        return ResponseEntity.ok(student);
    }


    @GetMapping("query")
    public ResponseEntity<Student> studentRequestVariable(@RequestParam(name = "id") int id,
                                                          @RequestParam(name = "firstName") String firstName,
                                                          @RequestParam(name = "lastName", required = true) String lastName,
                                                          HttpServletRequest request) {
        Student student = new Student(id, firstName, lastName);
        return ResponseEntity.ok(student);
    }


    //POST

    @PostMapping("create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        System.out.println(student.getId());
        System.out.println(student.getFirstName());
        System.out.println(student.getLastName());
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }
 
    // PUT
    @PutMapping("{id}/update")
    public ResponseEntity<Student> updateStudent(@PathVariable(name = "id") int studentId, @RequestBody Student student) {
        System.out.println(student.getFirstName());
        System.out.println(student.getLastName());
        return ResponseEntity.ok(student);
    }

    // DELETE
    @DeleteMapping("{id}/delete")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> deleteStudent(@PathVariable(name = "id") int studentId) {
        System.out.println(studentId);
        return ResponseEntity.ok("Student deleted");
    }
}