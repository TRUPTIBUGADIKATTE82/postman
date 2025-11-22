package com.example.Postman;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/students")
public class RestApplication {

    private Map<Integer, Student> studentDB = new HashMap<>();

    // CREATE (POST)
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        studentDB.put(student.getId(), student);
        return student;
    }

    // READ ALL (GET)
    @GetMapping
    public Collection<Student> getAllStudents() {
        return studentDB.values();
    }

    // READ ONE (GET)
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return studentDB.get(id);
    }

    // UPDATE (PUT)
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        studentDB.put(id, student);
        return student;
    }

    // DELETE (DELETE)
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentDB.remove(id);
        return "Student with ID " + id + " deleted";
    }
}

