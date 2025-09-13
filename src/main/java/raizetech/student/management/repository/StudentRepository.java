package raizetech.student.management.repository;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import raizetech.student.management.data.Student;
import raizetech.student.management.data.StudentsCourses;

/**
 * 受講生情報を扱うリポジトリ。
 *
 * 全件検索や単一条件での検索、コース情報の検索が行えるクラスです。
 */
@Mapper
public interface StudentRepository {
    List<Student> search();

    List<StudentsCourses> searchStudentsCourses();

/**
 *全件検索します。
 *
 *@return 全件検索した受講生情報の一覧
 */

    @Select("SELECT * FROM student WHERE course =#{course}")
    default List<Student> searchBycourse(String course) {
        return null;
    }

//    @Select("SELECT * FROM student WHERE ")
//    List<Student> search30() {
//        return null;
//    }


        List<Student> searchStudents ();
    }