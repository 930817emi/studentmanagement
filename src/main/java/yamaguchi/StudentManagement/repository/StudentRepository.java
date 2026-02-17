package yamaguchi.StudentManagement.repository;

import yamaguchi.StudentManagement.data.Student;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import yamaguchi.StudentManagement.data.Student;

@Mapper
public interface StudentRepository {

  @Select("SELECT * FROM student WHERE name = #{name}")
  Student searchByName(String name);

  @Select("SELECT * FROM student")
  List<Student> findAll();
}
