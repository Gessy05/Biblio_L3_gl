package sn.isi.biblio.dao.impl;

import sn.isi.biblio.dao.BookDao;
import sn.isi.biblio.model.Book;

import java.util.List;

public class BookDaoImpl  implements BookDao{

    @Override
    public Book create(Book book) {
        return null;
    }

    @Override
    public List<Book> getAll() {
        return List.of();
    }

    @Override
    public Book getById(int id) {
        return null;
    }

    @Override
    public boolean update(Book book) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }
}
