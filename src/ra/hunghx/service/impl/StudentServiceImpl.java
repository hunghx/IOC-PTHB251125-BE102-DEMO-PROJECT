package ra.hunghx.service.impl;

import org.mindrot.jbcrypt.BCrypt;
import ra.hunghx.dao.IStudentDao;
import ra.hunghx.dao.impl.StudentDaoImpl;
import ra.hunghx.model.Student;
import ra.hunghx.service.IStudentService;

public class StudentServiceImpl implements IStudentService {
    @Override
    public void register(Student student) {
        student.setPassword(BCrypt.hashpw(student.getPassword(),BCrypt.gensalt(12)));
        studentDao.saveStudent(student);
    }

    private static final IStudentDao studentDao = new StudentDaoImpl();

    @Override
    public Student login(String email, String pass) {
        Student s = studentDao.findStudentByEmail(email);
        if (s!=null && BCrypt.checkpw(pass,s.getPassword())){
            return s;
        }
        return null;
    }
}
