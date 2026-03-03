package ra.hunghx.dao.impl;

import ra.hunghx.dao.IStudentDao;
import ra.hunghx.model.Student;
import ra.hunghx.utils.ConnectionDB;

import java.sql.*;

public class StudentDaoImpl implements IStudentDao {
    @Override
    public void saveStudent(Student student) {
        String sql = "INSERT INTO STUDENT(name, dob, email, sex, phone, password)" +
                " values(?,?,?,?::bit,?,?)";
        try (
                Connection conn = ConnectionDB.getConnection();
                PreparedStatement pre = conn.prepareStatement(sql);
        ) {
            pre.setString(1, student.getName());
            pre.setDate(2, Date.valueOf(student.getDob()));
            pre.setString(3, student.getEmail());
            pre.setString(4, student.getSex()?"1":"0");
            pre.setString(5, student.getPhone());
            pre.setString(6, student.getPassword());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Student findStudentByEmail(String email) {
        String sql = "SELECT * FROM STUDENT WHERE EMAIL=?";
        try (
                Connection conn = ConnectionDB.getConnection();
                PreparedStatement pre = conn.prepareStatement(sql);
        ) {
            pre.setString(1, email);
            ResultSet rs = pre.executeQuery();
            if(rs.next()){
                return new Student(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDate(3).toLocalDate(),
                        rs.getString(4),
                        rs.getBoolean(5),
                        rs.getString(6),
                        rs.getString(7),
                        rs.getDate(8).toLocalDate()
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
