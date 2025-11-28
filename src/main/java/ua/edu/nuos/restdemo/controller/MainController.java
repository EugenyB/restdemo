package ua.edu.nuos.restdemo.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.edu.nuos.restdemo.dto.GroupDto;
import ua.edu.nuos.restdemo.model.Group;
import ua.edu.nuos.restdemo.service.GroupService;
import ua.edu.nuos.restdemo.service.StudentService;

import java.util.List;
import java.util.Optional;

@Controller
@AllArgsConstructor
@RequestMapping("/")
public class MainController {

    private final GroupService groupService;
    private final StudentService studentService;

    @GetMapping("/groups")
    public String groups(Model model) {
        model.addAttribute("groups", groupService.getAllGroups());
        return "groups";
    }

    @PostMapping("/groups/add")
    public String addGroup(@RequestParam("group_name") String name, @RequestParam String major) {
        groupService.saveGroup(name, major);
        return "redirect:/groups";
    }

    @GetMapping("/groups/delete/{id}")
    public String deleteGroup(@PathVariable Integer id) {
        groupService.deleteGroupById(id);
        return "redirect:/groups";
    }

    @PostMapping("/groups/edit")
    public String editGroup(@RequestParam("group_id") Integer id, @RequestParam("group_name") String name, @RequestParam String major) {
        groupService.updateGroup(id,name,major);
        return "redirect:/groups";
    }

    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("groups", groupService.getAllGroups());
        return "students";
    }

    @GetMapping("/students/group/{id}")
    public String studentsOfGroup(Model model, @PathVariable Integer id) {
        Optional<Group> group = groupService.findById(id);
        if (group.isPresent()) {
            model.addAttribute("group", group.get());
            model.addAttribute("groups", groupService.getAllGroups());
            return "students_of_group";
        }
        return "redirect:/groups";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam("student_name") String name, @RequestParam("student_rating") Double rating, @RequestParam("group_id") Integer groupId) {
        studentService.saveStudent(name, rating, groupId);
        return "redirect:/students";
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }

    @PostMapping("/students/edit")
    public String updateStudent(@RequestParam("student_id") Integer id, @RequestParam("student_name") String name, @RequestParam("student_rating") Double rating, @RequestParam("group_id") Integer groupId) {
        studentService.updateStudent(id, name, rating, groupId);
        return "redirect:/students";
    }

    @PostMapping("/students_g/add")
    public String studentGroupAdd(@RequestParam("student_name") String name, @RequestParam("student_rating") Double rating, @RequestParam("group_id") Integer groupId) {
        studentService.saveStudent(name, rating, groupId);
        return "redirect:/students/group/" + groupId;
    }
}
