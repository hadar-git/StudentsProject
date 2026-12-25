package dao.daodb;

import dao.CourseDAO;
import dao.exceptions.AlreadyExistsException;
import dao.exceptions.NotFoundException;
import model.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseDAODB implements CourseDAO {

    private static CourseDAODB instance;

    private ConnectionPool connectionPool;

    private CourseDAODB() throws SQLException {
        connectionPool = ConnectionPool.getInstance();
    }

    public static synchronized CourseDAODB getInstance() throws SQLException {
        if (instance == null) {
            instance = new CourseDAODB();
        }
        return instance;
    }

    @Override
    public void add(Course course) throws AlreadyExistsException, SQLException {
        if (isExistById(course.getId())) {
            throw new AlreadyExistsException("Course " + course.getId() + " already exists");
        }
        String sql = "INSERT INTO course (id, name, day, start_time, end_time, sum_hours, price) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setLong(1, course.getId());
            statement.setString(2, course.getName());
            statement.setString(3, course.getDay().name());
            statement.setObject(4, course.getStartTime());
            statement.setObject(5, course.getEndTime());
            statement.setInt(6, course.getSumHours());
            statement.setDouble(7, course.getPrice());
            statement.executeUpdate();
        }
    }

    @Override
    public void update(Course course) throws NotFoundException, SQLException {
        if (!isExistById(course.getId())) {
            throw new NotFoundException("Course " + course.getId() + " not found");
        }
        String sql = "UPDATE course SET name = ?, day = ?, start_time = ?, end_time = ?, sum_hours = ?, price = ? WHERE id = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, course.getName());
            statement.setString(2, course.getDay().name());
            statement.setObject(3, course.getStartTime());
            statement.setObject(4, course.getEndTime());
            statement.setInt(5, course.getSumHours());
            statement.setDouble(6, course.getPrice());
            statement.setLong(7, course.getId());
            statement.executeUpdate();
        }
    }

    @Override
    public void delete(long id) throws NotFoundException, SQLException {
        if (!isExistById(id)) {
            throw new NotFoundException("Course " + id + " not found");
        }
        String sql = "DELETE FROM course WHERE id = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setLong(1, id);
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Course> findById(long id) throws SQLException {
        String sql = "SELECT * FROM course WHERE id = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setLong(1, id);
            return readCourses(statement).stream().findFirst();
        }
    }

    @Override
    public List<Course> getAll() throws SQLException {
        String sql = "SELECT * FROM course";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            return readCourses(statement);
        }
    }

    @Override
    public boolean isExistById(long id) throws SQLException {
        return findById(id).isPresent();
    }

    @Override
    public List<Course> findByName(String name) throws SQLException {
        String sql = "SELECT * FROM course WHERE name = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, name);
            return readCourses(statement);
        }
    }

    @Override
    public List<Course> findByDay(DayOfWeek day) throws SQLException {
        String sql = "SELECT * FROM course WHERE day = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, day.name());
            return readCourses(statement);
        }
    }

    private List<Course> readCourses(PreparedStatement statement) throws SQLException {
        List<Course> courses = new ArrayList<>();
        try (ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                courses.add(toCourse(result));
            }
        }
        return courses;
    }

    private Course toCourse(ResultSet result) throws SQLException {
        return new Course(
                result.getLong("id"),
                result.getString("name"),
                DayOfWeek.valueOf(result.getString("day")),
                result.getObject("start_time", LocalTime.class),
                result.getObject("end_time", LocalTime.class),
                result.getInt("sum_hours"),
                result.getDouble("price"));
    }

}
