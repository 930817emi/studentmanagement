package yamaguchi.StudentManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import yamaguchi.StudentManagement.data.Student;
import yamaguchi.StudentManagement.repository.StudentRepository;

@SpringBootApplication
@RestController
public class StudentManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementApplication.class, args);
	}
	@Autowired
	private StudentRepository repository;

	private String name = "Enami Kouji";
	private String age = "37";



	@GetMapping("/studentInfo")
	public String getStudentInfo() {
		Student student = repository.searchByName("TanakaTarou");
		if (student == null) {
			return "TanakaTarouhamitukarimasen";}
		return student.getName() + " " + student.getAge() + "toshi";

	}

	@PostMapping("/studentInfo")
	public void setStudentInfo(@RequestParam String name, @RequestParam String age) {
		this.name = name;
		this.age = age;
	}

//	@GetMapping("/hello")
//	public String hello(){
//		return "やまぐち！";
//
//	}
//
//	@GetMapping("/evening")
//	public String evening(){
//		return "こんにちは！！！！";
//
//	}


}
