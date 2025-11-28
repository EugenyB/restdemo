package ua.edu.nuos.restdemo.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.nuos.restdemo.model.Student;
import ua.edu.nuos.restdemo.repository.GroupRepository;
import ua.edu.nuos.restdemo.repository.StudentRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public void saveStudent(String name, Double rating, Integer groupId) {
        groupRepository.findById(groupId).ifPresent(group -> {
                Student student = new Student(name, rating);
                student.setGroup(group);
                studentRepository.save(student);
        });
    }

    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    public void updateStudent(Integer id, String name, Double rating, Integer groupId) {
        groupRepository.findById(groupId).ifPresent(group -> {
            studentRepository.findById(id).ifPresent(student -> {
                student.setName(name);
                student.setRating(rating);
                student.setGroup(group);
                studentRepository.save(student);
            });
        });
    }
}
