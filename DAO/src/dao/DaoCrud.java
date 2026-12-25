package dao;

import dao.exceptions.AlreadyExistsException;
import dao.exceptions.NotFoundException;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface DaoCrud<T> {

    Optional<T> findById(long id) throws SQLException;

    List<T> getAll() throws SQLException;

    void add(T t) throws AlreadyExistsException, SQLException;

    void update(T t) throws NotFoundException, SQLException;

    void delete(long id) throws NotFoundException, SQLException;

    boolean isExistById(long id) throws SQLException;

}
