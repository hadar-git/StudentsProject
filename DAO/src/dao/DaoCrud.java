package dao;

import java.util.List;
import java.util.Optional;

public interface DaoCrud<T> {

    Optional<T> findById(long id);

    List<T> getAll();

    void add(T t);

    void update(T t);

    void delete(long id);

    boolean isExistById(long id);

}
