package ra.hunghx.presentation;

import org.mindrot.jbcrypt.BCrypt;
import ra.hunghx.dao.IStudentDao;
import ra.hunghx.dao.impl.StudentDaoImpl;
import ra.hunghx.model.Student;
import ra.hunghx.service.IStudentService;
import ra.hunghx.service.impl.StudentServiceImpl;

import java.time.LocalDate;
import java.util.Scanner;

public class StudentView {
    public static Student userLogin = null;
    private static final IStudentService studentService = new StudentServiceImpl();
    public static void showMenuLogin(Scanner sc){
        // Nập thông tin
        System.out.println("Nhap email : ");
        String email = sc.nextLine();
        System.out.println("Nhap pass : ");
        String pass = sc.nextLine();

        Student s = studentService.login(email,pass);
        if (s!=null){
            System.out.println("Đăng nhập thành công");
            userLogin  = s;
            // chuyển sang menu của sinh viên
            sc.nextLine();
        }else {
            System.err.println("Thông tin đăng nhập ko đúng , vui long thử lai");
            showMenuLogin(sc);
        }
    }
    public static void showMenuRegister(Scanner sc){
        // B1 Nhập các thông tin cần thiết
        System.out.println("Nhập tên sinh viên");
        String name = sc.nextLine();
        // tạo 1 đối tượng Student
        System.out.println("Nhập ngày sinh (yyyy-MM-dd)"); // DateTimeFomatter
        LocalDate dob = LocalDate.parse(sc.nextLine());

        System.out.println("Nhập email ");
        String email = sc.nextLine();

        System.out.println("CHọn giới tính (true - nam / false - nữ)");
        boolean sex = Boolean.parseBoolean(sc.nextLine());

        System.out.println("Nhập Phone");
        String phone = sc.nextLine();
        System.out.println("Nhập pass");
        String pass = sc.nextLine();

        Student s = new Student(name,dob,email,sex,phone,pass);
        // Lưu vào DB
        studentService.register(s);
        // Quay qua trang đăng nhập
        showMenuLogin(sc);
    }
}
