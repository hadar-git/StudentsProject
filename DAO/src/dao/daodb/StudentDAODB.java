package dao.daodb;

import dao.StudentDAO;
import dao.exceptions.AlreadyExistsException;
import dao.exceptions.NotFoundException;
import model.Credentials;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDAODB implements StudentDAO {

    private static StudentDAODB instance;

    private ConnectionPool connectionPool;

    private StudentDAODB() throws SQLException {
        connectionPool = ConnectionPool.getInstance();
    }

    public static synchronized StudentDAODB getInstance() throws SQLException {
        if (instance == null) {
            instance = new StudentDAODB();
        }
        return instance;
    }

    @Override
    public void add(Student student) throws AlreadyExistsException, SQLException {
        if (isExistById(student.getId())) {
            throw new AlreadyExistsException("Student " + student.getId() + " already exists");
        }
        String sql = "INSERT INTO student (id, name, address, username, password, birth_date) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            Credentials credentials = student.getCredentials();
            statement.setLong(1, student.getId());
            statement.setString(2, student.getName());
            statement.setString(3, student.getAddress());
            statement.setString(4, credentials == null ? null : credentials.getUsername());
            statement.setString(5, credentials == null ? null : credentials.getPassword());
            statement.setObject(6, student.getBirthDate());
            statement.executeUpdate();
        }
    }

    @Override
    public void update(Student student) throws NotFoundException, SQLException {
        if (!isExistById(student.getId())) {
            throw new NotFoundException("Student " + student.getId() + " not found");
        }
        String sql = "UPDATE student SET name = ?, address = ?, username = ?, password = ?, birth_date = ? WHERE id = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            Credentials credentials = student.getCredentials();
            statement.setString(1, student.getName());
            statement.setString(2, student.getAddress());
            statement.setString(3, credentials == null ? null : credentials.getUsername());
            statement.setString(4, credentials == null ? null : credentials.getPassword());
            statement.setObject(5, student.getBirthDate());
            statement.setLong(6, student.getId());
            statement.executeUpdate();
        }
    }

    @Override
    public void delete(long id) throws NotFoundException, SQLException {
        if (!isExistById(id)) {
            throw new NotFoundException("Student " + id + " not found");
        }
        String sql = "DELETE FROM student WHERE id = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setLong(1, id);
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Student> findById(long id) throws SQLException {
        String sql = "SELECT * FROM student WHERE id = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setLong(1, id);
            return readStudents(statement).stream().findFirst();
        }
    }

    @Override
    public List<Student> getAll() throws SQLException {
        String sql = "SELECT * FROM student";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            return readStudents(statement);
        }
    }

    @Override
    public boolean isExistById(long id) throws SQLException {
        return findById(id).isPresent();
    }

    @Override
    public boolean isStudentExist(Credentials credentials) throws SQLException {
        return findByCredentials(credentials).isPresent();
    }

    @Override
    public Optional<Student> findByCredentials(Credentials credentials) throws SQLException {
        String sql = "SELECT * FROM student WHERE username = ? AND password = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, credentials.getUsername());
            statement.setString(2, credentials.getPassword());
            return readStudents(statement).stream()
                    .filter(student -> credentials.equals(student.getCredentials()))
                    .findFirst();
        }
    }

    @Override
    public List<Student> findByBirthDate(LocalDate birthDate) throws SQLException {
        String sql = "SELECT * FROM student WHERE birth_date = ?";
        try (Connection con = connectionPool.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setObject(1, birthDate);
            return readStudents(statement);
        }
    }

    private List<Student> readStudents(PreparedStatement statement) throws SQLException {
        List<Student> students = new ArrayList<>();
        try (ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                students.add(toStudent(result));
            }
        }
        return students;
    }

    private Student toStudent(ResultSet result) throws SQLException {
        String username = result.getString("username");
        Credentials credentials = username == null ? null : new Credentials(username, result.getString("password"));
        return new Student.Builder()
                .id(result.getLong("id"))
                .name(result.getString("name"))
                .address(result.getString("address"))
                .credentials(credentials)
                .birthDate(result.getObject("birth_date", LocalDate.class))
                .build();
    }

}
