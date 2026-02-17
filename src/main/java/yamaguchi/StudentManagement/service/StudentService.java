package yamaguchi.StudentManagement.service;


import java.util.List;
import org.springframework.stereotype.Service;
import yamaguchi.StudentManagement.data.Student;
import yamaguchi.StudentManagement.repository.StudentRepository;

@Service
public class StudentService {

  private StudentRepository repository;

  public StudentService(StudentRepository repository) {
    this.repository = repository;
  }

  public List<Student> findAll() {
    return repository.findAll();
  }
}
