package com.mpt.journal.controller;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// import java.util.Optional; // unused
import java.util.List;


@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping({"/", "/home"})
    public String home() {
        return "redirect:/students";
    }

    @GetMapping("/students")
    public String getAllStudents(Model model,
                                 @RequestParam(required = false) String name,
                                 @RequestParam(required = false) String lastName,
                                 @RequestParam(required = false) String firstName,
                                 @RequestParam(required = false) String middleName,
                                 @RequestParam(required = false) Integer groupId,
                                 @RequestParam(required = false, defaultValue = "false") Boolean includeDeleted,
                                 @RequestParam(required = false, defaultValue = "0") Integer page,
                                 @RequestParam(required = false, defaultValue = "10") Integer size) {
        List<StudentModel> data;
        if (name != null || lastName != null || firstName != null || middleName != null || groupId != null) {
            data = studentService.searchByParameter(name, lastName, firstName, middleName, groupId, includeDeleted);
        } else {
            data = studentService.findPage(page, size, includeDeleted);
        }
        int total = studentService.count(includeDeleted);
        model.addAttribute("students", data);
        model.addAttribute("page", page);
        model.addAttribute("size", Math.max(size, 10));
        model.addAttribute("total", total);
        return "studentList";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String lastName,
                             @RequestParam String firstName,
                             @RequestParam String middleName) {
        StudentModel newStudent = new StudentModel(0, name, lastName, firstName, middleName);
        studentService.addStudent(newStudent);
        return "redirect:/students";
    }

    @PostMapping("/students/update")
    public String updateStudent(@RequestParam int id,
                                @RequestParam String name,
                                @RequestParam String lastName,
                                @RequestParam String firstName,
                                @RequestParam String middleName) {
        StudentModel updatedStudent = new StudentModel(id, name, lastName, firstName, middleName);
        studentService.updateStudent(updatedStudent);
        return "redirect:/students";
    }

    @PostMapping("/students/delete")
    public String deleteStudent(@RequestParam int id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }


    @PostMapping("/students/soft-delete")
    public String softDelete(@RequestParam int id) {
        studentService.softDeleteStudent(id);
        return "redirect:/students";
    }


    @PostMapping("/students/restore")
    public String restore(@RequestParam int id) {
        studentService.restoreStudent(id);
        return "redirect:/students";
    }


    @PostMapping("/students/bulk-soft-delete")
    public String bulkSoftDelete(@RequestParam(value = "ids", required = false) List<Integer> ids) {
        if (ids != null && !ids.isEmpty()) {
            studentService.bulkDeleteSoft(ids);
        }
        return "redirect:/students";
    }


    @PostMapping("/students/bulk-hard-delete")
    public String bulkHardDelete(@RequestParam(value = "ids", required = false) List<Integer> ids) {
        if (ids != null && !ids.isEmpty()) {
            studentService.bulkDeleteHard(ids);
        }
        return "redirect:/students";
    }
}
