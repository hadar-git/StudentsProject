package dao;

import model.Course;

import java.time.DayOfWeek;
import java.util.List;

public interface CourseDAO extends DaoCrud<Course> {

    List<Course> findByName(String name);

    List<Course> findByDay(DayOfWeek day);

}
