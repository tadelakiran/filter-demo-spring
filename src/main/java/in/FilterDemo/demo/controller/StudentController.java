package in.FilterDemo.demo.controller;

import in.FilterDemo.demo.dto.Student;
import in.FilterDemo.demo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class StudentController {


    StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> register(@RequestBody  Student student){
        studentService.register(student);
        return ResponseEntity.ok("DONE");
    }


}
