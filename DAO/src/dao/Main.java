package dao;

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
        StudentDAO students = StudentDAOList.getInstance();
        CourseDAO courses = CourseDAOList.getInstance();

        Credentials danaLogin = new Credentials("dana", "1234");
        LocalDate birthDate = LocalDate.of(2005, 3, 14);

        try {
            students.add(new Student.Builder().id(1).name("Dana").credentials(danaLogin).birthDate(birthDate).build());
            students.add(new Student.Builder().id(2).name("Noa").birthDate(birthDate).build());

            System.out.println("All students: " + students.getAll().size());
            System.out.println("Student 1 exists: " + students.isExistById(1));
            System.out.println("Student 99 found: " + students.findById(99).isPresent());
            System.out.println("Login: " + students.isStudentExist(danaLogin));
            System.out.println("Same birth date: " + students.findByBirthDate(birthDate).size());

            students.update(new Student.Builder().id(2).name("Noa Levi").birthDate(birthDate).build());
            System.out.println("After update: " + students.findById(2).get().getName());

            students.delete(2);
            System.out.println("After delete: " + StudentDAOList.getInstance().getAll().size());

            courses.add(new Course(1, "Java", DayOfWeek.SUNDAY, LocalTime.of(9, 30), LocalTime.of(12, 0), 40, 1500));
            courses.add(new Course(2, "Algorithms", DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(13, 0), 60, 1800));

            System.out.println("Sunday courses: " + courses.findByDay(DayOfWeek.SUNDAY).size());
            System.out.println("Java course: " + courses.findByName("Java"));

            students.add(new Student.Builder().id(1).name("Another Dana").build());
            System.out.println("This line is not printed");
        } catch (AlreadyExistsException | NotFoundException | SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            students.delete(99);
        } catch (NotFoundException | SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
