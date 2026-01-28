package com.example.demo.service;

import com.example.demo.entity.Skill;
import com.example.demo.entity.Student;
import com.example.demo.repository.SkillRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SkillRepository skillRepository;

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public Skill addSkillToStudent(Long studentId, Skill skill) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        skill.setStudent(student);
        return skillRepository.save(skill);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Student> getStudentsBySkill(String skillName) {
        return skillRepository.findBySkillNameIgnoreCase(skillName)
                .stream()
                .map(Skill::getStudent)
                .distinct()
                .toList();
    }

    public Skill updateSkill(Long skillId, int level) {
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        skill.setLevel(level);
        return skillRepository.save(skill);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> getTopSkilledStudents() {
        return studentRepository.findAll()
                .stream()
                .sorted((s1, s2) ->
                        Integer.compare(
                                s2.getSkills().stream().mapToInt(Skill::getLevel).sum(),
                                s1.getSkills().stream().mapToInt(Skill::getLevel).sum()
                        )
                )
                .limit(3)
                .toList();
    }
}
