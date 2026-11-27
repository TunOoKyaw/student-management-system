package net.javporfo.student_management_system.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import net.javporfo.student_management_system.dto.StudentDto;
import net.javporfo.student_management_system.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;


@Controller 
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    
    //handle students list request method
    @GetMapping("/students")
    public String listStudents(Model model){
        List<StudentDto> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        return "students";
    }

    //handle add student request
    @GetMapping("/students/add")
    public String addStudent(Model model){
        //student model object store student form data
        StudentDto studentDto = new StudentDto();
        model.addAttribute("student", studentDto);
        return "create_student";
    }

    //student submit request handler method
    @PostMapping("/students")
    public String storeStudent(@Valid @ModelAttribute ("student") StudentDto student, 
    BindingResult result, Model model){

        if (result.hasErrors()) {
            model.addAttribute("student", student);
            return "create_student";
        }
        studentService.addStudent(student);
        return "redirect:/students";
    }

    //edit student request handler method
    @GetMapping("/students/{studentId}/edit")
    public String editStudent(@PathVariable ("studentId") Long studentId, Model model){
        StudentDto student = studentService.getStudentById(studentId);
        model.addAttribute("student",student);
        return "edit_student";
    }

    //edit student submit request submit student form handler method
    @PostMapping("/students/{studentId}")
    public String updateStudent(@PathVariable ("studentId") Long studentId,
    @Valid @ModelAttribute("student") StudentDto studentDto, BindingResult result, Model model){

        if (result.hasErrors()) {
            model.addAttribute("student", studentDto);
            return "edit_student";
        }
        studentDto.setId(studentId);
        studentService.updateStudent(studentDto);
        return "redirect:/students";
    }

    // delete student handler method
    @GetMapping("/students/{studentId}/delete")
    public String deleteStudent(@PathVariable ("studentId") Long studentId){
        studentService.deleteStudent(studentId);
        return "redirect:/students";
    }

    // view student request handler method
    @GetMapping("/students/{studentId}/view")
    public String viewStudent(@PathVariable("studentId") Long studentId, Model model){
        StudentDto studentDto = studentService.getStudentById(studentId);
        model.addAttribute("student", studentDto);
        return "view_student";
    }
}
