package dao;

import model.Credentials;
import model.Student;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StudentDAO extends DaoCrud<Student> {

    boolean isStudentExist(Credentials credentials) throws SQLException;
    Optional<Student> findByCredentials(Credentials credentials) throws SQLException;
    List<Student> findByBirthDate(LocalDate birthDate) throws SQLException;
}
