package dao;

import java.util.List;

public interface Repository<T> {
    int add(T t);
    List<T> getAll();
    T getById(int id);
    int update(T t);
    int delete(int id);
}
