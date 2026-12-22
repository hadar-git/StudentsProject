package dao;

import model.Course;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class CourseDAOList implements CourseDAO {

    private static CourseDAOList instance = new CourseDAOList();

    private Map<Long, Course> _courses;

    private CourseDAOList() {
        _courses = new HashMap<>();
    }

    public static CourseDAOList getInstance() {
        return instance;
    }

    @Override
    public List<Course> findByName(String name) {
        return _courses.values().stream()
                .filter(course -> name.equals(course.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Course> findByDay(DayOfWeek day) {
        return _courses.values().stream()
                .filter(course -> day.equals(course.getDay()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Course> findById(long id) {
        Course course = _courses.get(id);
        return Optional.ofNullable(course);
    }

    @Override
    public List<Course> getAll() {
        return new ArrayList<>(_courses.values());
    }

    @Override
    public void add(Course course) {
        _courses.put(course.getId(), course);
    }

    @Override
    public void update(Course course) {
        _courses.replace(course.getId(), course);
    }

    @Override
    public void delete(long id) {
        _courses.remove(id);
    }

    @Override
    public boolean isExistById(long id) {
        return _courses.containsKey(id);
    }

}
