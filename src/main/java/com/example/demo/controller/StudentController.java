package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.exception.StudentNotFoundException;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Home page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Show single student
    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id, Model model) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found"));

        model.addAttribute("student", student);

        return "student";
    }

    // Show all students
    @GetMapping("/students")
    public String getAllStudents(Model model) {

        List<Student> list = studentRepository.findAll();

        model.addAttribute("students", list);

        return "students";
    }

    // Show Add Student page
    @GetMapping("/add")
    public String showAddForm() {
        return "addStudent";
    }

    // Save student
    @PostMapping("/addStudent")
    public String addStudent(@RequestParam int id,
                             @RequestParam String name,
                             @RequestParam String department) {

        Student s = new Student();
        s.setId(id);
        s.setName(name);
        s.setDepartment(department);

        studentRepository.save(s);

        return "redirect:/students";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {

        studentRepository.deleteById(id);

        return "redirect:/students";
    }
}