package dao;

import model.Credentials;
import model.Student;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StudentDAO extends DaoCrud<Student> {

    boolean isStudentExist(Credentials credentials);
    Optional<Student> findByCredentials(Credentials credentials);
    List<Student> findByBirthDate(LocalDate birthDate);
}
