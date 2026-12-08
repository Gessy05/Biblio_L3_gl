package sn.isi.biblio.dao;

import java.util.List;

public interface GenericDao<T> {
    T create(T t);
    List<T> getAll();
    T getById(int id);
    boolean update(T t);
    boolean delete(int id);
}
