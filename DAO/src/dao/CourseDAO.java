package dao;

import model.Course;

import java.sql.SQLException;
import java.time.DayOfWeek;
import java.util.List;

public interface CourseDAO extends DaoCrud<Course> {

    List<Course> findByName(String name) throws SQLException;

    List<Course> findByDay(DayOfWeek day) throws SQLException;

}
