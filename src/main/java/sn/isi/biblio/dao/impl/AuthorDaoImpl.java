package sn.isi.biblio.dao.impl;

import sn.isi.biblio.dao.AuthorDao;
import sn.isi.biblio.model.Author;

import java.util.List;

public class AuthorDaoImpl implements AuthorDao {
    @Override
    public Author create(Author author) {
        return null;
    }

    @Override
    public List<Author> getAll() {
        return List.of();
    }

    @Override
    public Author getById(int id) {
        return null;
    }

    @Override
    public boolean update(Author author) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }
}
