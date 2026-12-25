package dao.daodb;

import dao.CourseDAO;
import dao.StudentDAO;
import dao.exceptions.AlreadyExistsException;
import dao.exceptions.NotFoundException;
import model.Course;
import model.Credentials;
import model.Student;

import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {
        try {
            CourseDAO courses = CourseDAODB.getInstance();
            StudentDAO students = StudentDAODB.getInstance();

            courses.add(new Course(1001, "Java", DayOfWeek.SUNDAY, LocalTime.of(9, 30), LocalTime.of(12, 0), 40, 1500));
            System.out.println("Course from DB: " + courses.findById(1001).get());

            courses.update(new Course(1001, "Advanced Java", DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(13, 0), 60, 1800));
            System.out.println("After update: " + courses.findByDay(DayOfWeek.MONDAY));

            Credentials danaLogin = new Credentials("dana", "1234");
            LocalDate birthDate = LocalDate.of(2005, 3, 14);

            students.add(new Student.Builder().id(1001).name("Dana").address("Haifa").credentials(danaLogin).birthDate(birthDate).build());
            System.out.println("Student from DB: " + students.findByCredentials(danaLogin).get());
            System.out.println("Wrong password: " + students.isStudentExist(new Credentials("dana", "0000")));
            System.out.println("Same birth date: " + students.findByBirthDate(birthDate).size());

            courses.delete(1001);
            students.delete(1001);
            System.out.println("Course exists after delete: " + courses.isExistById(1001));

            students.delete(1001);
        } catch (AlreadyExistsException | NotFoundException | SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
