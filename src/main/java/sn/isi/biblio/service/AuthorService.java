package sn.isi.biblio.service;

import sn.isi.biblio.dao.AuthorDao;
import sn.isi.biblio.dao.impl.AuthorDaoImpl;
import sn.isi.biblio.model.Author;

public class AuthorService {
    private AuthorDao authorDao = new AuthorDaoImpl();
    public Author saveAuthor() {
        Author author =  Author.builder()
                .lastName("Last_name")
                .firstName("First_name")
                .nationality("Nationality")
                .build();
        return authorDao.create(author);
    }
}