package com.example.demo.controller;

import com.example.demo.entity.Skill;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @PostMapping("/{id}/skills")
    public Skill addSkill(@PathVariable Long id, @RequestBody Skill skill) {
        return studentService.addSkillToStudent(id, skill);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/skill/{skillName}")
    public List<Student> getStudentsBySkill(@PathVariable String skillName) {
        return studentService.getStudentsBySkill(skillName);
    }

    @PutMapping("/skills/{skillId}")
    public Skill updateSkill(@PathVariable Long skillId,
                             @RequestParam int level) {
        return studentService.updateSkill(skillId, level);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }

    @GetMapping("/top")
    public List<Student> getTopStudents() {
        return studentService.getTopSkilledStudents();
    }
}
