package ra.hunghx.dao;

import ra.hunghx.model.Student;

public interface IStudentDao {
    void saveStudent(Student student);
    Student findStudentByEmail(String email);
}
