package ra.hunghx.service;

import ra.hunghx.model.Student;

public interface IStudentService {
    void register(Student student);
    Student login(String email, String pass);
}
