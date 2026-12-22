package dao;

import model.Credentials;
import model.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentDAOList implements StudentDAO{

    private static StudentDAOList instance = new StudentDAOList();

    private Map<Long, Student> _students;

    private  StudentDAOList() {
        _students = new HashMap<>();
    }
    public static StudentDAOList getInstance() {
        return instance;
    }

    @Override
    public boolean isStudentExist(Credentials credentials) {
        return findByCredentials(credentials).isPresent();
    }

    @Override
    public Optional<Student> findByCredentials(Credentials credentials) {
        return _students.values().stream()
                .filter(student -> credentials.equals(student.getCredentials()))
                .findFirst();
    }

    @Override
    public List<Student> findByBirthDate(LocalDate birthDate) {
        return _students.values().stream()
                .filter(student -> birthDate.equals(student.getBirthDate()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Student> findById(long id) {
        Student student = _students.get(id);
        return Optional.ofNullable(student);
    }

    @Override
    public List<Student> getAll() {
        return new ArrayList<>(_students.values());
    }

    @Override
    public void add(Student student) {
        _students.put(student.getId(), student);
    }

    @Override
    public void update(Student student) {
        _students.replace(student.getId(), student);
    }

    @Override
    public void delete(long id) {
        _students.remove(id);
    }

    @Override
    public boolean isExistById(long id) {
        return _students.containsKey(id);
    }
}
