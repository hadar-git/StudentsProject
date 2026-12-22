package model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Credentials credentials = new Credentials("dana", "1234");
        Course course = new Course(1, "Java", DayOfWeek.SUNDAY, LocalTime.of(9, 30), LocalTime.of(12, 0), 40, 1500);

        Student student = new Student.Builder()
                .id(1)
                .name("Dana")
                .address("Haifa")
                .credentials(credentials)
                .birthDate(LocalDate.of(2005, 3, 14))
                .build();

        student.getCourses().put(course, new ArrayList<>());
        student.getCourses().get(course).add(95);

        System.out.println(student);
    }

}
