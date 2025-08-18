package raizetech.student.management;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StudentRepository {

    @Select("SELECT * FROM student WHERE course =#{course}")
    default List<Student> searchBycourse(String course) {
        return null;
    }
}
