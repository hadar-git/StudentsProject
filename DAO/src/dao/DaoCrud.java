package dao;

import dao.exceptions.AlreadyExistsException;
import dao.exceptions.NotFoundException;

import java.util.List;
import java.util.Optional;

public interface DaoCrud<T> {

    Optional<T> findById(long id);

    List<T> getAll();

    void add(T t) throws AlreadyExistsException;

    void update(T t) throws NotFoundException;

    void delete(long id) throws NotFoundException;

    boolean isExistById(long id);

}
