package yamaguchi.StudentManagement.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import yamaguchi.StudentManagement.data.Student;
import yamaguchi.StudentManagement.service.StudentService;

@RestController
@RequestMapping("/students-courses")
public class StudentController {

  private final StudentService service;

  public StudentController(StudentService service) {
    this.service = service;
  }

  @GetMapping
  public List<Student> getAll() {
    return service.findAll();
  }
}
